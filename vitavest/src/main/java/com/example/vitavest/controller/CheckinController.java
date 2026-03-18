package com.example.vitavest.controller;

import com.example.vitavest.model.User;
import com.example.vitavest.service.CheckinService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class CheckinController {

    @Autowired
    private CheckinService checkinService;

    @GetMapping("/checkin")
    public String checkinPage(HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        return "checkin";
    }

    @PostMapping("/checkin")
    public String saveCheckin(@RequestParam int mood,
                              @RequestParam int stress,
                              @RequestParam String note,
                              HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        User user = (User) session.getAttribute("loggedUser");
        checkinService.saveCheckin(user, mood, stress, note);
        return "redirect:/dashboard";
    }
}