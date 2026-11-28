package org.example.application;

import org.example.domain.Book;
import org.example.domain.Purchase;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static java.lang.Double.valueOf;

@Service
public class PurchaseService {
    private static final int MAX_PURCHASES = 50;
    private final PurchaseRepository purchaseRepository;
    private final BookRepository bookRepository;
    public PurchaseService(PurchaseRepository purchaseRepository, BookRepository bookRepository)
    {
        this.bookRepository = bookRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public List<Purchase> getAllPurchases(){
        return purchaseRepository.findAll();
    }
    public Purchase createPurchase(String bookId, String customerName, int quantity){
        if(purchaseRepository.findAll().size() >= MAX_PURCHASES)
        {
            throw new RuntimeException("Purchase storage is full (max " + MAX_PURCHASES + " records)");
        }
        Book book = bookRepository.findById(bookId).orElseThrow(()-> new IllegalArgumentException("Book not found: " + bookId));
        double totalPrice = book.getPrice() * valueOf(quantity);
        Purchase purchase = new Purchase(UUID.randomUUID().toString(), bookId, customerName, quantity, totalPrice, LocalDateTime.now());
        return purchaseRepository.save(purchase);
    }
}
