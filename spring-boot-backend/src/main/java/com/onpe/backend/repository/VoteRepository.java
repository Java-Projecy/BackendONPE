package com.onpe.backend.repository;

import com.onpe.backend.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, String> {
    Optional<Vote> findByUserId(String userId);
    boolean existsByUserId(String userId);
    List<Vote> findByCandidateId(String candidateId);

    @Query("SELECT COUNT(v) FROM Vote v")
    long countTotalVotes();

    @Query("SELECT v.candidateId as candidateId, COUNT(v) as count FROM Vote v GROUP BY v.candidateId")
    List<Map<String, Object>> countVotesByCandidate();

    @Query("SELECT v FROM Vote v ORDER BY v.createdAt DESC")
    List<Vote> findAllOrderByCreatedAtDesc();
}