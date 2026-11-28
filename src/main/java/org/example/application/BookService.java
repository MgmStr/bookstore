package org.example.application;

import org.example.domain.Book;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository)
    {
        this.bookRepository=bookRepository;
    }
    public List<Book> getAllBook(){
        return bookRepository.findAll();
    }
    public Optional<Book> getBookById(String id)
    {
        return bookRepository.findById(id);
    }
    public Book createBook(Book book){
        return bookRepository.save(book);
    }
    public Book updateBook(String id, Book book)
    {
        bookRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Book not found: " + id));
        return bookRepository.save(new Book(id, book.getTitle(), book.getAuthor(), book.getPrice()));
    }
    public void deleteBook(String id){
        bookRepository.deleteById(id);
    }
}
