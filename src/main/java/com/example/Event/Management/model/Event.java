package com.example.Event.Management.model;

public class Event {
    private Long id;
    private String name;
    private String date;
    private String location;

    // Конструкторлар
    public Event() {}

    public Event(Long id, String name, String date, String location) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.location = location;
    }

    // Геттерлер мен сеттерлер
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}