package com.onpe.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

public class CandidateDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CandidateBase {
        @NotBlank(message = "Name is required")
        private String name;

        @NotBlank(message = "Party is required")
        private String party;

        private String description;
        private String imageUrl;
        private List<String> proposals;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CandidateCreate extends CandidateBase {
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CandidateResponse extends CandidateBase {
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class VoteCount {
        private String candidateId;
        private int voteCount;
    }
}