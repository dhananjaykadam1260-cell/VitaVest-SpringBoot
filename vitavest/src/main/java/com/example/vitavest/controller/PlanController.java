package com.example.vitavest.controller;

import com.example.vitavest.service.PlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlanController {

    @Autowired
    private PlanService planService;

    @GetMapping("/pricing")
    public String pricing(Model model) {
        model.addAttribute("plans", planService.getAllPlansOrderedByPrice());
        return "pricing";
    }

    @PostMapping("/select-plan")
    public String selectPlan(@RequestParam int planId,
                             @RequestParam String planName,
                             @RequestParam int duration,
                             @RequestParam String price,
                             Model model) {
        model.addAttribute("planId",   planId);
        model.addAttribute("planName", planName);
        model.addAttribute("duration", duration);
        model.addAttribute("price",    price);
        return "redirect:/payment";
    }
}