package com.skrrt.sktas.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "receipts")
public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "receipt_id")
    private Long receiptId;

    @Column(name = "expense_id", nullable = false)
    private Long expenseId;

    @Column(name = "uploaded_by", nullable = false)
    private Long uploadedBy;

    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @Column(name = "content_type", nullable = false, length = 100)
    private String contentType;

    @Column(name = "file_size", nullable = false)
    private long fileSize;

    @Lob
    @Column(name = "file_data",
            nullable = false,
            columnDefinition = "MEDIUMBLOB")
    private byte[] fileData;

    @Column(name = "uploaded_at", nullable = false)
    private LocalDateTime uploadedAt;

    protected Receipt() {
    }

    public Receipt(
            Long expenseId,
            Long uploadedBy,
            String fileName,
            String contentType,
            byte[] fileData) {

        this.expenseId = expenseId;
        this.uploadedBy = uploadedBy;
        this.fileName = fileName;
        this.contentType = contentType;
        this.fileData = fileData.clone();
        this.fileSize = fileData.length;
        this.uploadedAt = LocalDateTime.now();
    }

    public Long getReceiptId() {
        return receiptId;
    }

    public Long getExpenseId() {
        return expenseId;
    }

    public Long getUploadedBy() {
        return uploadedBy;
    }

    public String getFileName() {
        return fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public byte[] getFileData() {
        return fileData.clone();
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
}
