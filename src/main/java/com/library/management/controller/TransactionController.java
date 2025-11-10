package com.library.management.controller;

import com.library.management.model.Book;
import com.library.management.model.TransactionRecord;
import com.library.management.repository.BookRepository;
import com.library.management.repository.TransactionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionRepository txRepo;
    private final BookRepository bookRepo;

    public TransactionController(TransactionRepository txRepo, BookRepository bookRepo) {
        this.txRepo = txRepo; this.bookRepo = bookRepo;
    }

    @GetMapping
    public String list(Model model) {
        List<TransactionRecord> txs = txRepo.findAll();
        model.addAttribute("transactions", txs);
        return "transactions";
    }

    // Borrow: user enters member name and book title manually
    @PostMapping("/borrow")
    public String borrow(@RequestParam String memberName, @RequestParam String bookTitle) {
        Book b = bookRepo.findByTitle(bookTitle);
        if (b != null && b.isAvailable()) {
            b.setAvailable(false);
            bookRepo.save(b);
        }
        txRepo.save(new TransactionRecord(memberName, bookTitle, LocalDate.now()));
        return "redirect:/transactions";
    }

    // Return by transaction id
    @PostMapping("/return")
    public String returnBook(@RequestParam Long txId) {
        TransactionRecord tx = txRepo.findById(txId).orElse(null);
        if (tx != null && tx.getReturnDate() == null) {
            tx.setReturnDate(LocalDate.now());
            txRepo.save(tx);
            // mark book available if exists
            Book b = bookRepo.findByTitle(tx.getBookTitle());
            if (b != null) { b.setAvailable(true); bookRepo.save(b); }
        }
        return "redirect:/transactions";
    }
}
