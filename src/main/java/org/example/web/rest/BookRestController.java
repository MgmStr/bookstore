package org.example.web.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.example.application.BookService;
import org.example.domain.Book;
import org.example.web.Dto.BookDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Книги", description = "Операции для управления книгами")
public class BookRestController {

    private final BookService bookService;
    public BookRestController(BookService bookService)
    {
        this.bookService = bookService;
    }

    @Operation(summary = "Получить все книги", description = "Возвращает список всех книг в магазине")
    @GetMapping
    public List<BookDto> getAll(){
        return bookService.getAllBook().stream().map(b -> new BookDto(b.getId(), b.getTitle(), b.getAuthor(), b.getPrice())).toList();
    }

    @Operation(summary = "Получить книгу по ID")
    @GetMapping("/{id}")
    public BookDto getById(@PathVariable String id) {
        return bookService.getBookById(id).map(b -> new BookDto(b.getId(), b.getTitle(), b.getAuthor(), b.getPrice()))
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto create(@Valid @RequestBody BookDto dto) {
        Book book = new Book(UUID.randomUUID().toString(),
                dto.title(), dto.author(), dto.price());
        Book saved = bookService.createBook(book);
        return new BookDto(saved.getId(), saved.getTitle(), saved.getAuthor(), saved.getPrice());
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable String id, @Valid @RequestBody BookDto dto) {
        Book book = new Book(id, dto.title(), dto.author(), dto.price());
        Book updated = bookService.updateBook(id, book);
        return new BookDto(updated.getId(), updated.getTitle(), updated.getAuthor(), updated.getPrice());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        bookService.deleteBook(id);
    }
}

