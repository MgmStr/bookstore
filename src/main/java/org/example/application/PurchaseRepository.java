package org.example.application;

import org.example.domain.Purchase;

import java.util.List;

public interface PurchaseRepository {
    List<Purchase> findAll();
    Purchase save(Purchase purchase);
}
