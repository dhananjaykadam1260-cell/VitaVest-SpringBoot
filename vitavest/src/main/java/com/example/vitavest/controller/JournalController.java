package com.example.vitavest.controller;

import com.example.vitavest.model.User;
import com.example.vitavest.service.JournalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class JournalController {

    @Autowired
    private JournalService journalService;

    @GetMapping("/journal")
    public String journalPage(HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        return "journal";
    }

    @PostMapping("/journal")
    public String saveJournal(@RequestParam String title,
                              @RequestParam String content,
                              HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        User user = (User) session.getAttribute("loggedUser");
        journalService.saveJournal(user, title, content);
        return "redirect:/dashboard";
    }
}