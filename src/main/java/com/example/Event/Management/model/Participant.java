package com.example.Event.Management.model;

public class Participant {
    private Long id;
    private String fullName;
    private String email;
    private Long eventId; // Қатысатын оқиғаның ID-сі

    public Participant() {}

    public Participant(Long id, String fullName, String email, Long eventId) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.eventId = eventId;
    }

    // Геттерлер мен сеттерлер
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }
}