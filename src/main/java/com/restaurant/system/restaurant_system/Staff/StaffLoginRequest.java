package com.restaurant.system.restaurant_system.Staff;

public class StaffLoginRequest {
    private String staffId;
    private String rolePassword;

    public StaffLoginRequest() {
    }

    public StaffLoginRequest(String staffId, String rolePassword) {
        this.staffId = staffId;
        this.rolePassword = rolePassword;
    }
    // Getters and setters
    public String getStaffId() {
        return staffId;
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
}
