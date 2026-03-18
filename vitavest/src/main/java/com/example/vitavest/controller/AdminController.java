package com.example.vitavest.controller;

import com.example.vitavest.model.Plan;
import com.example.vitavest.service.AdminDashboardService;
import com.example.vitavest.service.AdminFeedbackService;
import com.example.vitavest.service.AdminPaymentService;
import com.example.vitavest.service.AdminPlanService;
import com.example.vitavest.service.AdminUserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminController {

    @Autowired
    private AdminDashboardService adminDashboardService;

    @Autowired
    private AdminUserService adminUserService;
    
    @Autowired
    private AdminPlanService adminPlanService;
    
    @Autowired
    private AdminFeedbackService adminFeedbackService;
    
    @Autowired
    private AdminPaymentService adminPaymentService;


    @GetMapping("/adminlogin")
    public String adminLoginPage() {
        return "adminlogin";
    }

    @PostMapping("/adminlogin")
    public String adminLogin(@RequestParam String username,
                             @RequestParam String password,
                             HttpSession session,
                             Model model) {
        if ("admin@gmail.com".equals(username) && "admin123".equals(password)) {
            session.setAttribute("admin", username);
            return "redirect:/admin-dashboard";
        }
        model.addAttribute("error", "Invalid admin credentials");
        return "adminlogin";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";

        model.addAttribute("totalUsers",    adminDashboardService.getTotalUsers());
        model.addAttribute("totalCheckins", adminDashboardService.getTotalCheckins());
        model.addAttribute("totalJournals", adminDashboardService.getTotalJournals());
        model.addAttribute("activeSubs",    adminDashboardService.getActiveSubs());
        model.addAttribute("newFeedback",   adminDashboardService.getNewFeedback());
        model.addAttribute("avgMood",       adminDashboardService.getAvgMood());
        return "admin-dashboard";
    }

    @GetMapping("/admin-users")
    public String adminUsers(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        model.addAttribute("users", adminUserService.getAllUsers());
        return "admin-users";
    }

    @PostMapping("/admin-users/delete")
    public String deleteUser(@RequestParam Long id, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        adminUserService.deleteUser(id);
        return "redirect:/admin-users";
    }

    @GetMapping("/adminlogout")
    public String adminLogout(HttpSession session) {
        session.removeAttribute("admin");
        return "redirect:/adminlogin";
    }
    


    @GetMapping("/admin-plans")
    public String adminPlans(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        model.addAttribute("plans", adminPlanService.getAllPlans());
        return "admin-plans";
    }

    @PostMapping("/admin-plans/delete")
    public String deletePlan(@RequestParam Integer id, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        try {
            adminPlanService.deletePlan(id);
            return "redirect:/admin-plans?msg=deleted";
        } catch (Exception e) {
            return "redirect:/admin-plans?msg=error";
        }
    }
    
   
    @GetMapping("/admin-feedback")
    public String adminFeedback(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        model.addAttribute("feedbacks", adminFeedbackService.getAllFeedbacks());
        return "admin-feedback";
    }

    @PostMapping("/admin-feedback/delete")
    public String deleteFeedback(@RequestParam Long id, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        try {
            adminFeedbackService.deleteFeedback(id);
            return "redirect:/admin-feedback?msg=deleted";
        } catch (Exception e) {
            return "redirect:/admin-feedback?msg=error";
        }
    }
    
    @GetMapping("/admin-plans/add")
    public String addPlanPage(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        model.addAttribute("plan", new Plan());
        return "admin-plans-add";
    }

    @PostMapping("/admin-plans/add")
    public String addPlan(@ModelAttribute Plan plan, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        try {
            adminPlanService.addPlan(plan);
            return "redirect:/admin-plans/add?msg=added"; // ✅ stay on add page
        } catch (Exception e) {
            return "redirect:/admin-plans/add?msg=error";
        }
    }
    
    @GetMapping("/admin-payments")
    public String adminPayments(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/adminlogin";
        model.addAttribute("subscriptions", adminPaymentService.getAllSubscriptions());
        return "admin-payments";
    }
    
}