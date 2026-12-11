package org.example.web;

import org.example.application.BookService;
import org.example.application.PurchaseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

    @Controller
    public class PageController {
        private final BookService bookService;
        public PageController(BookService bookService) { this.bookService = bookService; }

        @GetMapping("/")          public String books(Model m)   { m.addAttribute("books", bookService.getAllBook()); return "books"; }
        @GetMapping("/checkout")  public String checkout(Model m){ m.addAttribute("books", bookService.getAllBook()); return "checkout"; }
        @GetMapping("/purchases") public String purchases()      { return "purchases"; }
        @GetMapping("/login")     public String login()          { return "login"; }
    }

