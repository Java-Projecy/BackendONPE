package com.onpe.backend.service;

import com.onpe.backend.dto.CandidateDTO;
import com.onpe.backend.entity.Candidate;
import com.onpe.backend.repository.CandidateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public List<CandidateDTO.CandidateResponse> getAllCandidates() {
        return candidateRepository.findByIsActiveTrueOrderByName().stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    public CandidateDTO.CandidateResponse getCandidateById(String id) {
        Candidate candidate = candidateRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Candidate not found"));
        return convertToResponse(candidate);
    }

    public CandidateDTO.CandidateResponse createCandidate(CandidateDTO.CandidateCreate candidateCreate) {
        Candidate candidate = new Candidate();
        candidate.setName(candidateCreate.getName());
        candidate.setParty(candidateCreate.getParty());
        candidate.setDescription(candidateCreate.getDescription());
        candidate.setImageUrl(candidateCreate.getImageUrl());
        candidate.setProposals(candidateCreate.getProposals());
        candidate.setActive(true);

        Candidate saved = candidateRepository.save(candidate);
        return convertToResponse(saved);
    }

    public CandidateDTO.VoteCount getCandidateVoteCount(String candidateId) {
        long count = candidateRepository.countVotesByCandidateId(candidateId);
        return new CandidateDTO.VoteCount(candidateId, (int) count);
    }

    private CandidateDTO.CandidateResponse convertToResponse(Candidate candidate) {
        CandidateDTO.CandidateResponse response = new CandidateDTO.CandidateResponse();
        response.setId(candidate.getId());
        response.setName(candidate.getName());
        response.setParty(candidate.getParty());
        response.setDescription(candidate.getDescription());
        response.setImageUrl(candidate.getImageUrl());
        response.setProposals(candidate.getProposals());
        response.setCreatedAt(candidate.getCreatedAt());
        response.setUpdatedAt(candidate.getUpdatedAt());
        return response;
    }
}