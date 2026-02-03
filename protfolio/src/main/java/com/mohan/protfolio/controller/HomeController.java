package com.mohan.protfolio.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {
    @GetMapping("/home")
    public String home(Model model){
        return "home";
    }

    @GetMapping("/skills")
    public String skills(Model model){
        return "skills";
    }
    @GetMapping("/education")
    public String education(Model model){
        return "education";
    }


}
