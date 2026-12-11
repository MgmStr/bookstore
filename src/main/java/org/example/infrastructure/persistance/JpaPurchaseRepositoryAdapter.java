package org.example.infrastructure.persistance;

import org.example.application.PurchaseRepository;
import org.example.domain.Purchase;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("inmemory")
public class JpaPurchaseRepositoryAdapter implements PurchaseRepository {

    private final PurchaseJpaRepository jpa;

    public JpaPurchaseRepositoryAdapter(PurchaseJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override public List<Purchase> findAll() { return jpa.findAll(); }
    @Override public long count() { return jpa.count(); }
    @Override public Purchase save(Purchase purchase) { return jpa.save(purchase); }
    @Override
    public void deleteById(String Id){
        if (jpa.existsById(Id)) jpa.deleteById(Id);
    }
}
