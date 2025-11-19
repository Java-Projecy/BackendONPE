package com.onpe.backend.repository;

import com.onpe.backend.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, String> {
    List<Candidate> findByIsActiveTrue();
    List<Candidate> findByIsActiveTrueOrderByName();

    @Query("SELECT COUNT(v) FROM Vote v WHERE v.candidateId = :candidateId")
    long countVotesByCandidateId(String candidateId);
}