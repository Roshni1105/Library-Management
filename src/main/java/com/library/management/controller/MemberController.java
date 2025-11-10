package com.library.management.controller;

import com.library.management.model.Member;
import com.library.management.repository.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberRepository repo;
    public MemberController(MemberRepository repo) { this.repo = repo; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", repo.findAll());
        return "members";
    }

    @PostMapping("/add")
    public String add(Member member) {
        repo.save(member);
        return "redirect:/members";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id) {
        repo.deleteById(id);
        return "redirect:/members";
    }
}
