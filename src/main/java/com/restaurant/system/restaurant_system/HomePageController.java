package com.restaurant.system.restaurant_system;

import com.restaurant.system.restaurant_system.Orders.OrderService;
import com.restaurant.system.restaurant_system.Reservations.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {
    private final OrderService orderService;
    private final ReservationService reservationService;

    public HomePageController(OrderService orderService, ReservationService reservationService) {
        this.orderService = orderService;
        this.reservationService = reservationService;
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
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "manager-dashboard";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/";
    }
}
