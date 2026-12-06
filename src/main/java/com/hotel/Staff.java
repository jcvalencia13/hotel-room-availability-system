package com.hotel;

public class Staff extends User {
    private final String role;
    public Staff(String id, String name, String contact, String role) { super(id, name, contact); this.role = role; }
    public String getRole() { return role; }
}
