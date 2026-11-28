package org.example.web.Dto;


import java.time.LocalDateTime;

public record PurchaseDto(
        String id,
        String bookId,
        String customerName,
        int quantity,
        double totalPrice,
        LocalDateTime createdAt
) {}
