package com.skrrt.sktas.repository;

import com.skrrt.sktas.model.Receipt;
import com.skrrt.sktas.dto.ReceiptResponse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReceiptRepository
        extends JpaRepository<Receipt, Long> {

    @Query("""
            SELECT new com.skrrt.sktas.dto.ReceiptResponse(
                r.receiptId,
                r.expenseId,
                r.uploadedBy,
                r.fileName,
                r.contentType,
                r.fileSize,
                r.uploadedAt
            )
            FROM Receipt r
            WHERE r.expenseId = :expenseId
            ORDER BY r.receiptId DESC
            """)
    List<ReceiptResponse> findReceiptsByExpenseId(
            @Param("expenseId") Long expenseId
    );

    boolean existsByExpenseId(Long expenseId);
}
