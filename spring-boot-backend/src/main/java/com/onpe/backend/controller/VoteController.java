package com.onpe.backend.controller;

import com.onpe.backend.dto.VoteDTO;
import com.onpe.backend.service.VoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/votes")
@RequiredArgsConstructor
public class VoteController {

    private final VoteService voteService;

    @PostMapping
    public ResponseEntity<VoteDTO.VoteResponse> createVote(
            @RequestBody VoteDTO.VoteCreate voteCreate,
            Authentication authentication) {
        try {
            String userId = authentication.getName();
            VoteDTO.VoteResponse vote = voteService.createVote(voteCreate, userId);
            return ResponseEntity.status(201).body(vote);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/check")
    public ResponseEntity<VoteDTO.VoteCheck> checkUserVote(Authentication authentication) {
        try {
            String userId = authentication.getName();
            VoteDTO.VoteCheck voteCheck = voteService.checkUserVote(userId);
            return ResponseEntity.ok(voteCheck);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<VoteDTO.VoteResponse>> getAllVotes(Authentication authentication) {
        // In a real implementation, you'd check for admin role
        try {
            List<VoteDTO.VoteResponse> votes = voteService.getAllVotes();
            return ResponseEntity.ok(votes);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/statistics")
    public ResponseEntity<VoteDTO.VoteStatistics> getVoteStatistics() {
        try {
            VoteDTO.VoteStatistics statistics = voteService.getVoteStatistics();
            return ResponseEntity.ok(statistics);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/counts")
    public ResponseEntity<VoteDTO.VoteCounts> getVoteCounts() {
        try {
            VoteDTO.VoteCounts voteCounts = voteService.getVoteCounts();
            return ResponseEntity.ok(voteCounts);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}