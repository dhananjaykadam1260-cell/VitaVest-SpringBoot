package com.example.vitavest.controller;

import com.example.vitavest.model.User;
import com.example.vitavest.service.DashboardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) return "redirect:/login";

        int userId = user.getId().intValue();

        model.addAttribute("userName",    dashboardService.getUserName(userId));
        model.addAttribute("planName",    dashboardService.getPlanName(userId));
        model.addAttribute("planStatus",  dashboardService.getPlanStatus(userId));
        model.addAttribute("planEndDate", dashboardService.getPlanEndDate(userId));
        model.addAttribute("checkins",    dashboardService.getCheckinCount(userId));
        model.addAttribute("journals",    dashboardService.getJournalCount(userId));
        model.addAttribute("goals",       dashboardService.getGoalCount(userId));
        model.addAttribute("recentCheckins", dashboardService.getRecentCheckins(userId));
        model.addAttribute("recentJournals", dashboardService.getRecentJournals(userId));
        model.addAttribute("recentFeedbacks", dashboardService.getRecentFeedbacks(userId));

        return "dashboard";
    }

    @PostMapping("/dashboard/feedback")
    public String submitFeedback(@RequestParam String feedback,
                                 HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) return "redirect:/login";
        dashboardService.saveFeedback(user.getId().intValue(), feedback);
        return "redirect:/dashboard";
    }

    @PostMapping("/dashboard/feedback/delete")
    public String deleteFeedback(@RequestParam int deleteId,
                                 HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) return "redirect:/login";
        dashboardService.deleteFeedback(deleteId, user.getId().intValue());
        return "redirect:/dashboard";
    }
}