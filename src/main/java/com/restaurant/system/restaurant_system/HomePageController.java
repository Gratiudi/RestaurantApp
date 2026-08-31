package com.restaurant.system.restaurant_system;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {

    @GetMapping("/")
    public String homepage() {
        return "homepage";
    }

    @GetMapping("/server-dashboard")
    public String serverDashboard() {
        return "server-dashboard";
    }

    @GetMapping("/kitchen-dashboard")
    public String kitchenDashboard() {
        return "kitchen-dashboard";
    }

    @GetMapping("/manager-dashboard")
    public String managerDashboard() {
        return "manager-dashboard";
    }

    @GetMapping("/reservation")
    public String reservation() {
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}
