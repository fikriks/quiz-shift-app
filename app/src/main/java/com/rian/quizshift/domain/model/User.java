package com.rian.quizshift.domain.model;

public class User {
    private final int id;
    private final String username;
    private final String fullName;
    private final String email;
    private final String phone;
    private final String status;
    private final String jenjang;

    public User(int id, String username, String fullName, String email, String phone, String status, String jenjang) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.jenjang = jenjang;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getStatus() { return status; }
    public String getJenjang() { return jenjang; }

    public String getInitials() {
        if (fullName == null || fullName.isEmpty()) {
            return username != null ? username.substring(0, 1).toUpperCase() : "?";
        }
        String[] names = fullName.split(" ");
        if (names.length >= 2) {
            return (names[0].charAt(0) + "" + names[names.length - 1].charAt(0)).toUpperCase();
        }
        return fullName.substring(0, 1).toUpperCase();
    }
}
