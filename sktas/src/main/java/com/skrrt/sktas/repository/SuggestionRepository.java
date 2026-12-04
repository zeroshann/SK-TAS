package com.skrrt.sktas.repository;

import com.skrrt.sktas.model.Suggestion;
import com.skrrt.sktas.model.SuggestionStatus;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SuggestionRepository
        extends JpaRepository<Suggestion, Long> {

    List<Suggestion> findByResidentIdOrderBySuggestionIdDesc(
            Long residentId
    );

    List<Suggestion> findByStatusOrderBySuggestionIdDesc(
            SuggestionStatus status
    );

    List<Suggestion> findAllByOrderBySuggestionIdDesc();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT s FROM Suggestion s
            WHERE s.suggestionId = :id
            """)
    Optional<Suggestion> findByIdForUpdate(
            @Param("id") Long id
    );
}
