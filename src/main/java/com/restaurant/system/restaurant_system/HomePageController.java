package com.restaurant.system.restaurant_system;

import com.restaurant.system.restaurant_system.Orders.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {
    private final OrderService orderService;

    public HomePageController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String homepage() {
        return "homepage";
    }

    @GetMapping("/server-dashboard")
    public String serverDashboard(Model model) {
        model.addAttribute("orders", orderService.getOrdersByStatus("Ready"));
        return "server-dashboard";
    }

    @GetMapping("/kitchen-dashboard")
    public String kitchenDashboard(Model model) {
        model.addAttribute("pendingOrders", orderService.getOrdersByStatus("Pending"));
        model.addAttribute("preparingOrders", orderService.getOrdersByStatus("Preparing"));
        return "kitchen-dashboard";
    }

    @GetMapping("/manager-dashboard")
    public String managerDashboard(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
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
