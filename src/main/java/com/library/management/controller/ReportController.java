package com.library.management.controller;

import com.library.management.repository.BookRepository;
import com.library.management.repository.MemberRepository;
import com.library.management.repository.TransactionRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final TransactionRepository txRepo;

    public ReportController(BookRepository bookRepo, MemberRepository memberRepo, TransactionRepository txRepo) {
        this.bookRepo = bookRepo; this.memberRepo = memberRepo; this.txRepo = txRepo;
    }

    @GetMapping
    public String reports(Model model) {
        long totalBooks = bookRepo.count();
        long totalMembers = memberRepo.count();
        long borrowed = bookRepo.findAll().stream().filter(b -> !b.isAvailable()).count();
        long totalTx = txRepo.count();
        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("totalMembers", totalMembers);
        model.addAttribute("borrowed", borrowed);
        model.addAttribute("totalTx", totalTx);
        return "reports";
    }
}
