package org.example.infrastructure.persistance;

import org.example.domain.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseJpaRepository extends JpaRepository<Purchase, String> {}