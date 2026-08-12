package com.restaurant.system.restaurant_system.Staff;

import com.restaurant.system.restaurant_system.Orders.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "api/v1/Staff")
public class StaffController {
    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }
    @GetMapping
    public String showServerDashboard() {
        return "server-dashboard"; // This is the Thymeleaf template name
    }

    @PostMapping("/login")
    public String login(@ModelAttribute StaffLoginRequest loginRequest, Model model) {
        Staff staff = staffService.validateLogin(loginRequest.getStaffId(), loginRequest.getRolePassword());
        if (staff != null) {
            switch (staff.getStaffRole()) {
                case "Manager":
                    return "redirect:/menu"; // Redirect to the Manager's dashboard (menu management)
                case "Server":
                    return "redirect:/server-dashboard"; // Redirect to the Server's dashboard
                case "KitchenStaff":
                    return "redirect:/kitchen-dashboard"; // Redirect to the Kitchen Staff's dashboard
                default:
                    model.addAttribute("error", "Invalid role. Please contact admin.");
                    return "login";
            }
        } else {
            model.addAttribute("error", "Invalid credentials. Please try again.");
            return "login";
        }
    }


    @GetMapping("/test")
        public String testEndpoint() {
            return "StaffController is working.";
        }

        @GetMapping("/login")
        public String loginPage() {
            return "login";
        }
    }



 /*   @GetMapping
    public List<Staff> getStaffs(){
        return staffService.getStaff();
    }
}*/

