package org.example.application;

import org.example.domain.Book;
import org.example.domain.Purchase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static java.lang.Double.valueOf;

@Service
public class PurchaseService {
    private static final int MAX_PURCHASES=50;
    private final PurchaseRepository purchaseRepository;
    private final BookRepository bookRepository;

    public PurchaseService(PurchaseRepository purchaseRepository, BookRepository bookRepository)
    {
        this.purchaseRepository = purchaseRepository;
        this.bookRepository = bookRepository;
    }
    public List<Purchase> getAllPurchases(){
        return purchaseRepository.findAll();
    }

    @Transactional
    public Purchase createPurchase(String bookId, String customerName, int quantity){
        Book book = bookRepository.findById(bookId).orElseThrow(()-> new IllegalArgumentException("Book not found: "+ bookId));
        double totalPrice = book.getPrice() * valueOf(quantity);
        Purchase purchase = new Purchase(UUID.randomUUID().toString(), bookId, customerName, quantity, totalPrice, LocalDateTime.now());
        return purchaseRepository.save(purchase);
    }
    public List<Purchase> getPurchasesFor(String username, boolean admin) {
        return admin
                ? purchaseRepository.findAll()
                : purchaseRepository.findAll().stream()
                  .filter(p -> username.equals(p.getCustomerName()))
                  .toList();
    }
    @Transactional
    public void deletePurchase(String id) {
        purchaseRepository.deleteById(id);
    }
}
