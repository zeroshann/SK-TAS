package com.skrrt.sktas.controller;

import com.skrrt.sktas.model.Receipt;
import com.skrrt.sktas.dto.ReceiptResponse;
import com.skrrt.sktas.service.ReceiptService;
import com.skrrt.sktas.security.SktasUserDetails;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ContentDisposition;
import org.springframework.http.CacheControl;

import java.util.List;

@RestController
@RequestMapping("/api/receipts")
public class ReceiptController {

    private final ReceiptService receiptService;

    public ReceiptController(
            ReceiptService receiptService) {

        this.receiptService = receiptService;
    }

    @PostMapping(
            value = "/expense/{expenseId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ReceiptResponse> uploadReceipt(
            @PathVariable Long expenseId,
            @RequestParam("file") MultipartFile file,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        ReceiptResponse response =
                receiptService.uploadReceipt(
                        expenseId,
                        principal.getUserId(),
                        file
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/expense/{expenseId}")
    public List<ReceiptResponse> getReceiptsByExpense(
            @PathVariable Long expenseId) {

        return receiptService
                .getReceiptsByExpense(expenseId);
    }

    @GetMapping("/{receiptId}/download")
    public ResponseEntity<byte[]> downloadReceipt(
            @PathVariable Long receiptId) {

        Receipt receipt =
                receiptService.getReceipt(receiptId);

        String disposition =
                ContentDisposition.attachment()
                        .filename(receipt.getFileName())
                        .build()
                        .toString();

        return ResponseEntity.ok()
                .contentType(
                        MediaType.parseMediaType(
                                receipt.getContentType()
                        )
                )
                .contentLength(receipt.getFileSize())
                .cacheControl(CacheControl.noStore())
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        disposition
                )
                .header(
                        "X-Content-Type-Options",
                        "nosniff"
                )
                .body(receipt.getFileData());
    }
}
