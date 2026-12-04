
package com.skrrt.sktas.repository;

import com.skrrt.sktas.model.Project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.math.BigDecimal;
import java.util.Optional;

public interface ProjectRepository
        extends JpaRepository<Project, Long> {

    @Query("SELECT COALESCE(SUM(p.allocatedBudget), 0) FROM Project p")
    BigDecimal getTotalAllocatedBudget();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Project p WHERE p.projectId = :id")
    Optional<Project> findByIdForUpdate(@Param("id") Long id);
}
