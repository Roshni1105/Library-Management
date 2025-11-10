package com.library.management.controller;

import com.library.management.model.Book;
import com.library.management.repository.BookRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookRepository repo;
    public BookController(BookRepository repo) { this.repo = repo; }

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        List<Book> books = (q == null || q.isBlank()) ? repo.findAll() : repo.findByTitleContainingIgnoreCase(q);
        model.addAttribute("books", books);
        return "books";
    }

    @PostMapping("/add")
    public String add(Book book) {
        book.setAvailable(true);
        repo.save(book);
        return "redirect:/books";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id) {
        repo.deleteById(id);
        return "redirect:/books";
    }
}
