package com.restaurant.system.restaurant_system.Staff;

import org.springframework.stereotype.Service;

@Service
public class StaffService {
    private final StaffRepository staffRepository;

    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }
    public Staff validateLogin(String staffId, String password) {
        return staffRepository.findByStaffIdAndRolePassword(staffId, password);
    }
}

