package org.example.web.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.example.application.PurchaseService;
import org.example.domain.Purchase;
import org.example.web.Dto.PurchaseDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@Tag(name = "покупки", description = "Операции для управления покупками")
public class PurchaseRestController {

    private final PurchaseService purchaseService;

    public PurchaseRestController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping
    public List<PurchaseDto> getAll() {
        return purchaseService.getAllPurchases().stream()
                .map(p -> new PurchaseDto(p.getId(), p.getBookId(), p.getCustomerName(),
                        p.getQuantity(), p.getTotalPrice(), p.getCreatedAt()))
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseDto create(@Valid @RequestBody CreatePurchaseRequest request) {
        Purchase purchase = purchaseService.createPurchase(
                request.bookId(), request.customerName(), request.quantity());
        return new PurchaseDto(purchase.getId(), purchase.getBookId(),
                purchase.getCustomerName(), purchase.getQuantity(),
                purchase.getTotalPrice(), purchase.getCreatedAt());
    }

    public record CreatePurchaseRequest(String bookId, String customerName, int quantity) {}
}
