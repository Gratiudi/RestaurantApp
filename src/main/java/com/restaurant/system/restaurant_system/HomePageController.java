package com.restaurant.system.restaurant_system;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {

    @GetMapping("/")
    public String homepage() {
        return "homepage"; // Thymeleaf will resolve this to 'resources/templates/homepage.html'
    }
}
