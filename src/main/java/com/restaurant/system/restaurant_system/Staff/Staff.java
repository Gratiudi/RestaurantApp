package com.restaurant.system.restaurant_system.Staff;

import jakarta.persistence.*;

@Entity
//@Table(name = "Staff")
public class Staff {
    @Id
    private String staffId;

    private String rolePassword;

    private String staffRole;

    public String getStaffId() {
        return staffId;
    }
    public Staff() {}

    public Staff(String staffId, String rolePassword, String staffRole) {
        this.staffId = staffId;
        this.rolePassword = rolePassword;
        this.staffRole = staffRole;
    }
    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getRolePassword() {
        return rolePassword;
    }

    public void setRolePassword(String rolePassword) {
        this.rolePassword = rolePassword;
    }

    public String getStaffRole() {
        return staffRole;
    }

    public void setStaffRole(String staffRole) {
        this.staffRole = staffRole;
    }
}




