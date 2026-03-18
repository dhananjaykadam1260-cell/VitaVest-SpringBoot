package com.example.vitavest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/") public String home() { return "LandingPage"; }
    @GetMapping("/login") public String login() { return "login"; }
    @GetMapping("/register") public String register() { return "register"; }
    @GetMapping("/about") public String about() { return "about"; }
    @GetMapping("/features") public String features() { return "features"; }
    @GetMapping("/contact") public String contact() { return "contact"; }
    @GetMapping("/learnmore") public String learnmore() { return "learnmore"; }
}