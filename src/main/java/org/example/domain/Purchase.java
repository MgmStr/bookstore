package org.example.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Purchase {
    private final String id;
    private final String bookId;
    private final String customerName;
    private final int quantity;
    private final double totalPrice;
    private final LocalDateTime createdAt;

    public Purchase(String id, String bookId, String customerName,
                    int quantity, double totalPrice, LocalDateTime createdAt) {
        this.id = Objects.requireNonNull(id);
        this.bookId = Objects.requireNonNull(bookId);
        this.customerName = Objects.requireNonNull(customerName);
        this.quantity = quantity;
        this.totalPrice = Objects.requireNonNull(totalPrice);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public String getId() {
        return id;
    }

    public String getBookId() {
        return bookId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
