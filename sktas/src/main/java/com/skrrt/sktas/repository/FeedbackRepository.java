package com.skrrt.sktas.repository;

import com.skrrt.sktas.model.Feedback;
import com.skrrt.sktas.dto.FeedbackSummary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FeedbackRepository
        extends JpaRepository<Feedback, Long> {

    boolean existsByProjectIdAndResidentId(
            Long projectId,
            Long residentId
    );

    boolean existsByProjectId(Long projectId);

    Optional<Feedback> findByProjectIdAndResidentId(
            Long projectId,
            Long residentId
    );

    List<Feedback> findByProjectIdOrderByFeedbackIdDesc(
            Long projectId
    );

    @Query("""
            SELECT new com.skrrt.sktas.dto.FeedbackSummary(
                f.projectId,
                COUNT(f),
                AVG(f.rating)
            )
            FROM Feedback f
            WHERE f.projectId = :projectId
            GROUP BY f.projectId
            """)
    Optional<FeedbackSummary> getSummary(
            @Param("projectId") Long projectId
    );
}
