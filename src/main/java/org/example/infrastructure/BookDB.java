package org.example.infrastructure;

import org.example.application.BookRepository;
import org.example.domain.Book;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("!inmemory")
public class BookDB implements BookRepository {
    private final Map<String, Book> storage = new ConcurrentHashMap<>();

    @Override
    public List<Book> findAll() {
        return List.copyOf(storage.values());
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Book save(Book book) {
        storage.put(book.getId(),book);
        return book;
    }

    @Override
    public void deleteById(String id) {
        storage.remove(id);
    }
}
