package com.onpe.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public class VoteDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteCreate {
        @NotBlank(message = "Candidate ID is required")
        private String candidateId;

        @NotBlank(message = "Full name is required")
        private String fullName;

        @NotBlank(message = "DNI is required")
        private String dni;

        @NotBlank(message = "Phone is required")
        private String phone;

        @NotBlank(message = "Department is required")
        private String department;

        @NotBlank(message = "Province is required")
        private String province;

        @NotBlank(message = "District is required")
        private String district;

        @NotBlank(message = "Address is required")
        private String address;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteResponse {
        private String id;
        private String candidateId;
        private String userId;
        private String fullName;
        private String dni;
        private String phone;
        private String department;
        private String province;
        private String district;
        private String address;
        private LocalDateTime createdAt;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteCheck {
        private boolean hasVoted;
        private String candidateId;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteStatistics {
        private int totalVotes;
        private java.util.Map<String, Integer> votesByCandidate;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteCounts {
        private boolean success;
        private int totalVotes;
        private java.util.List<CandidateVoteCount> candidates;
        private String lastUpdated;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CandidateVoteCount {
        private String candidateId;
        private String candidateName;
        private String party;
        private int voteCount;
        private double percentage;
    }
}