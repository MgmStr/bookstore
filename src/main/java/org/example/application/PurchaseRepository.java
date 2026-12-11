package org.example.application;

import org.example.domain.Purchase;

import java.util.List;

public interface PurchaseRepository {
    List<Purchase> findAll();
    long count();
    Purchase save(Purchase purchase);
    void deleteById(String Id);
}
