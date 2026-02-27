package com.example.Event.Management.model;

public class EventManager {
    private Long id;
    private String fullName;
    private String phone;
    private String department;  // Бөлімі (IT, HR, Marketing)

    public EventManager() {}

    public EventManager(Long id, String fullName, String phone, String department) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.department = department;
    }

    // Геттерлер мен сеттерлер
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}