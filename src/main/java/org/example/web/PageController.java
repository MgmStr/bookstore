package org.example.web;

import org.example.application.BookService;
import org.example.application.PurchaseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    private final BookService bookService;
    private final PurchaseService purchaseService;

    public PageController(BookService bookService, PurchaseService purchaseService)
    {
        this.bookService = bookService;
        this. purchaseService = purchaseService;
    }

    @GetMapping("/")
    public String books(Model model){
        model.addAttribute("books", bookService.getAllBook());
        return "books";
    }

    @GetMapping("/checkout")
    public String checkout(Model model)
    {
        model.addAttribute("books", bookService.getAllBook());
        return "checkout";
    }

    @GetMapping("/purchases")
    public String purchases(Model model)
    {
        model. addAttribute("purchases", purchaseService.getAllPurchases());
        return "purchases";
    }
}
