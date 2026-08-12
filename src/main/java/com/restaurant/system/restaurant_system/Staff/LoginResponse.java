package com.restaurant.system.restaurant_system.Staff;

public class LoginResponse {
    private String redirectUrl;

    public LoginResponse(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }
}
