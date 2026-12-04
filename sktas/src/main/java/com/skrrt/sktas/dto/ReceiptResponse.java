package com.skrrt.sktas.dto;

import java.time.LocalDateTime;

public record ReceiptResponse(

        Long receiptId,
        Long expenseId,
        Long uploadedBy,
        String fileName,
        String contentType,
        long fileSize,
        LocalDateTime uploadedAt

) {
}
