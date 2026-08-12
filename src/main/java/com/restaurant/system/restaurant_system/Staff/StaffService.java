package com.restaurant.system.restaurant_system.Staff;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService{
    private final StaffRepository staffRepository;

    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }
    public String login(StaffLoginRequest loginRequest) {
        Staff staff = staffRepository.findByStaffIdAndRolePassword(
                loginRequest.getStaffId(),
                loginRequest.getRolePassword()
        );
        if (staff != null) {
            switch (staff.getStaffRole()) {
                case "Manager":
                    return "/menu"; // Redirect to the menu management page
                case "Server":
                    return "/server-dashboard"; // Replace with actual server page URL
                case "KitchenStaff":
                    return "/kitchen-dashboard"; // Replace with actual kitchen page URL
            }
        }
        return null;
    }
    public Staff validateLogin(String staffId, String password) {
        return staffRepository.findByStaffIdAndRolePassword(staffId, password);
    }



}

