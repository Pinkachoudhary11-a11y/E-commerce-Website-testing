package com.model;

public class Logout {
    private String email;
    private boolean active;

    public Logout() {}

    public Logout(String email, boolean active) {
        this.email = email;
        this.active = active;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}