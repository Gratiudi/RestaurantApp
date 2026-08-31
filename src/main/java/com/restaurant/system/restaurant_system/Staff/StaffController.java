package com.restaurant.system.restaurant_system.Staff;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(path = "/api/v1/Staff")
public class StaffController {
    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute StaffLoginRequest loginRequest, Model model) {
        Staff staff = staffService.validateLogin(loginRequest.getStaffId(), loginRequest.getRolePassword());
        if (staff == null) {
            model.addAttribute("error", "Invalid credentials. Please try again.");
            return "login";
        }

        return switch (staff.getStaffRole()) {
            case "Manager" -> "redirect:/manager-dashboard";
            case "Server" -> "redirect:/server-dashboard";
            case "KitchenStaff" -> "redirect:/kitchen-dashboard";
            default -> {
                model.addAttribute("error", "Invalid role. Please contact admin.");
                yield "login";
            }
        };
    }
}

