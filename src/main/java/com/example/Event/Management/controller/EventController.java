package com.example.Event.Management.controller;

import com.example.Event.Management.model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private List<Event> events = new ArrayList<>();
    private Long counter = 1L;

    // Бастапқы деректер - 3 оқиға
    public EventController() {
        events.add(new Event(counter++, "Java Conference 2024", "2024-06-15", "Astana"));
        events.add(new Event(counter++, "Spring Boot Workshop", "2024-07-20", "Almaty"));
        events.add(new Event(counter++, "Tech Forum", "2024-08-10", "Online"));
    }

    // Барлық оқиғалар
    @GetMapping
    public List<Event> getAllEvents() {
        return events;
    }

    // ID бойынша
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        for (Event e : events) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    // Жаңа оқиға қосу
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        event.setId(counter++);
        events.add(event);
        return event;
    }

    // Оқиғаны жаңарту
    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody Event updatedEvent) {
        for (Event e : events) {
            if (e.getId().equals(id)) {
                e.setName(updatedEvent.getName());
                e.setDate(updatedEvent.getDate());
                e.setLocation(updatedEvent.getLocation());
                return e;
            }
        }
        return null;
    }

    // Оқиғаны жою
    @DeleteMapping("/{id}")
    public String deleteEvent(@PathVariable Long id) {
        events.removeIf(e -> e.getId().equals(id));
        return "Оқиға ID " + id + " жойылды";
    }
}