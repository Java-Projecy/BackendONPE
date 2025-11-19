package com.onpe.backend.service;

import com.onpe.backend.dto.VoteDTO;
import com.onpe.backend.entity.Candidate;
import com.onpe.backend.entity.Vote;
import com.onpe.backend.repository.CandidateRepository;
import com.onpe.backend.repository.VoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRepository voteRepository;
    private final CandidateRepository candidateRepository;

    public VoteDTO.VoteResponse createVote(VoteDTO.VoteCreate voteCreate, String userId) {
        // Check if user already voted
        if (voteRepository.existsByUserId(userId)) {
            throw new RuntimeException("User has already voted");
        }

        // Check if candidate exists
        Candidate candidate = candidateRepository.findById(voteCreate.getCandidateId())
            .orElseThrow(() -> new RuntimeException("Candidate not found"));

        Vote vote = new Vote();
        vote.setCandidateId(voteCreate.getCandidateId());
        vote.setUserId(userId);
        vote.setFullName(voteCreate.getFullName());
        vote.setDni(voteCreate.getDni());
        vote.setPhone(voteCreate.getPhone());
        vote.setDepartment(voteCreate.getDepartment());
        vote.setProvince(voteCreate.getProvince());
        vote.setDistrict(voteCreate.getDistrict());
        vote.setAddress(voteCreate.getAddress());

        Vote savedVote = voteRepository.save(vote);
        return convertToResponse(savedVote);
    }

    public VoteDTO.VoteCheck checkUserVote(String userId) {
        Vote existingVote = voteRepository.findByUserId(userId).orElse(null);
        return new VoteDTO.VoteCheck(
            existingVote != null,
            existingVote != null ? existingVote.getCandidateId() : null
        );
    }

    public List<VoteDTO.VoteResponse> getAllVotes() {
        return voteRepository.findAllOrderByCreatedAtDesc().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    public VoteDTO.VoteStatistics getVoteStatistics() {
        long totalVotes = voteRepository.countTotalVotes();
        List<Map<String, Object>> votesByCandidate = voteRepository.countVotesByCandidate();

        Map<String, Integer> votesMap = votesByCandidate.stream()
            .collect(Collectors.toMap(
                map -> (String) map.get("candidateId"),
                map -> ((Long) map.get("count")).intValue()
            ));

        VoteDTO.VoteStatistics stats = new VoteDTO.VoteStatistics();
        stats.setTotalVotes((int) totalVotes);
        stats.setVotesByCandidate(votesMap);
        return stats;
    }

    public VoteDTO.VoteCounts getVoteCounts() {
        List<Candidate> activeCandidates = candidateRepository.findByIsActiveTrue();
        long totalVotes = voteRepository.countTotalVotes();

        List<VoteDTO.CandidateVoteCount> candidateVoteCounts = activeCandidates.stream()
            .map(candidate -> {
                long voteCount = candidateRepository.countVotesByCandidateId(candidate.getId());
                double percentage = totalVotes > 0 ? (voteCount * 100.0) / totalVotes : 0.0;

                VoteDTO.CandidateVoteCount count = new VoteDTO.CandidateVoteCount();
                count.setCandidateId(candidate.getId());
                count.setCandidateName(candidate.getName());
                count.setParty(candidate.getParty());
                count.setVoteCount((int) voteCount);
                count.setPercentage(Math.round(percentage * 100.0) / 100.0);
                return count;
            })
            .sorted((a, b) -> Integer.compare(b.getVoteCount(), a.getVoteCount()))
            .collect(Collectors.toList());

        VoteDTO.VoteCounts result = new VoteDTO.VoteCounts();
        result.setSuccess(true);
        result.setTotalVotes((int) totalVotes);
        result.setCandidates(candidateVoteCounts);
        result.setLastUpdated(LocalDateTime.now().toString());
        return result;
    }

    private VoteDTO.VoteResponse convertToResponse(Vote vote) {
        VoteDTO.VoteResponse response = new VoteDTO.VoteResponse();
        response.setId(vote.getId());
        response.setCandidateId(vote.getCandidateId());
        response.setUserId(vote.getUserId());
        response.setFullName(vote.getFullName());
        response.setDni(vote.getDni());
        response.setPhone(vote.getPhone());
        response.setDepartment(vote.getDepartment());
        response.setProvince(vote.getProvince());
        response.setDistrict(vote.getDistrict());
        response.setAddress(vote.getAddress());
        response.setCreatedAt(vote.getCreatedAt());
        return response;
    }
}