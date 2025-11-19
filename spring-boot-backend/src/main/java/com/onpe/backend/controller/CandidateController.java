package com.onpe.backend.controller;

import com.onpe.backend.dto.CandidateDTO;
import com.onpe.backend.service.CandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor
public class CandidateController {

    private final CandidateService candidateService;

    @GetMapping
    public ResponseEntity<List<CandidateDTO.CandidateResponse>> getCandidates() {
        List<CandidateDTO.CandidateResponse> candidates = candidateService.getAllCandidates();
        return ResponseEntity.ok(candidates);
    }

    @GetMapping("/{candidateId}")
    public ResponseEntity<CandidateDTO.CandidateResponse> getCandidate(@PathVariable String candidateId) {
        try {
            CandidateDTO.CandidateResponse candidate = candidateService.getCandidateById(candidateId);
            return ResponseEntity.ok(candidate);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<CandidateDTO.CandidateResponse> createCandidate(
            @RequestBody CandidateDTO.CandidateCreate candidateCreate) {
        try {
            CandidateDTO.CandidateResponse candidate = candidateService.createCandidate(candidateCreate);
            return ResponseEntity.status(201).body(candidate);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{candidateId}/votes/count")
    public ResponseEntity<Map<String, Object>> getCandidateVoteCount(@PathVariable String candidateId) {
        try {
            CandidateDTO.VoteCount voteCount = candidateService.getCandidateVoteCount(candidateId);
            return ResponseEntity.ok(Map.of(
                "candidate_id", voteCount.getCandidateId(),
                "vote_count", voteCount.getVoteCount()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}