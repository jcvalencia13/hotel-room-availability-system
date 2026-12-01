package com.hotel;

public abstract class User {
    private final String id;
    private String name;
    private String contact;

    protected User(String id, String name, String contact) {
        if (id == null || id.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("ID and name required.");
        this.id = id; this.name = name; this.contact = contact == null ? "" : contact;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public void setName(String name) { if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required."); this.name = name; }
    public void setContact(String contact) { this.contact = contact == null ? "" : contact; }
}
