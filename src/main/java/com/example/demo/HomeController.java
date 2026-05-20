package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final Greeter greeter;

    public HomeController(Greeter greeter) {
        this.greeter = greeter;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("greeting", greeter.greet("Students"));
        return "index";
    }
}
