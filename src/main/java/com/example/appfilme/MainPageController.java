package com.example.appfilme;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainPageController {

    @GetMapping("/")
    public String showMainPage() {
        // Return the name of the main page template
        return "main-page";
    }
}
