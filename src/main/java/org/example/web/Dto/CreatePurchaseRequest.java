package org.example.web.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePurchaseRequest(
        @NotBlank(message = "bookId must not be blank")
        String bookId,

        @NotBlank(message = "customerName must not be blank")
        String customerName,

        @NotNull(message = "quantity must not be null")
        @Min(value = 1, message = "quantity must be at least 1")
        int quantity
) {}
