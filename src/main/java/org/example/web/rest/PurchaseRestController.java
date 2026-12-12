package org.example.web.rest;

import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.example.application.PurchaseService;
import org.example.domain.Purchase;
import org.example.web.Dto.CreatePurchaseRequest;
import org.example.web.Dto.PurchaseDto;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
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
    public List<PurchaseDto> getAll(Principal principal, Authentication authentication) {
        boolean admin = authentication.getAuthorities().stream()
                .anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()));
        return purchaseService.getPurchasesFor(principal.getName(), admin)
                .stream().map(this::toDto).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseDto create(@Valid @RequestBody CreatePurchaseRequest request, Principal principal) {
        System.out.println(">>> CONTROLLER REACHED! Principal: " + (principal != null ? principal.getName() : "null"));
        Purchase purchase = purchaseService.createPurchase(
                request.bookId(), principal.getName(), request.quantity());
        return toDto(purchase);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        purchaseService.deletePurchase(id);
    }

    private PurchaseDto toDto(Purchase p) {
        return new PurchaseDto(p.getId(), p.getBookId(), p.getCustomerName(),
                p.getQuantity(), p.getTotalPrice(), p.getCreatedAt());
    }

}
