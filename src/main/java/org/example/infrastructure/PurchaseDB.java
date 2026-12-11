package org.example.infrastructure;

import org.example.application.PurchaseRepository;
import org.example.domain.Purchase;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("!inmemory")
public class PurchaseDB implements PurchaseRepository {
    private final Map<String, Purchase> storage = new ConcurrentHashMap<>();

    @Override
    public List<Purchase> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public long count() {
        return storage.size();
    }

    @Override
    public Purchase save(Purchase purchase) {
        storage.put(purchase.getId(), purchase);
        return purchase;
    }
    @Override
    public void deleteById(String Id){
        storage.remove(Id);
    }
}
