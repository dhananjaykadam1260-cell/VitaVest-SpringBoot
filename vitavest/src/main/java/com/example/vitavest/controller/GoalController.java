package com.example.vitavest.controller;

import com.example.vitavest.model.User;
import com.example.vitavest.service.GoalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GoalController {

    @Autowired
    private GoalService goalService;

    @GetMapping("/goals")
    public String goalsPage(HttpSession session, Model model) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        User user = (User) session.getAttribute("loggedUser");
        model.addAttribute("goals", goalService.getUserGoals(user.getId()));
        return "goals";
    }

    @PostMapping("/goals/add")
    public String addGoal(@RequestParam String goal_name,
                          @RequestParam int target_value,
                          HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        User user = (User) session.getAttribute("loggedUser");
        goalService.addGoal(user, goal_name, target_value);
        return "redirect:/goals";
    }

    @PostMapping("/goals/complete")
    public String completeGoal(@RequestParam Long goalId,
                               HttpSession session) {
        if (session.getAttribute("loggedUser") == null) return "redirect:/login";
        User user = (User) session.getAttribute("loggedUser");
        goalService.completeGoal(goalId, user.getId());
        return "redirect:/goals";
    }
}