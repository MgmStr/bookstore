package org.example.infrastructure.persistance;

import org.example.application.BookRepository;
import org.example.domain.Book;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("inmemory")
public class JpaBookRepositoryAdapter implements BookRepository {

    private final BookJpaRepository jpa;

    public JpaBookRepositoryAdapter(BookJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override public List<Book> findAll() { return jpa.findAll(); }
    @Override public Optional<Book> findById(String id) { return jpa.findById(id); }
    @Override public Book save(Book book) { return jpa.save(book); }

    @Override
    public void deleteById(String id) {
        if (jpa.existsById(id)) {
            jpa.deleteById(id);
        }
    }
}
