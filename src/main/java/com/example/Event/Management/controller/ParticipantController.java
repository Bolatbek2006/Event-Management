package com.example.Event.Management.controller;

import com.example.Event.Management.model.Participant;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private List<Participant> participants = new ArrayList<>();
    private Long counter = 1L;

    // Бастапқы деректер - 3 қатысушы
    public ParticipantController() {
        participants.add(new Participant(counter++, "Камила Тәңірбергенова", "kamila@mail.com", 1L));
        participants.add(new Participant(counter++, "Азамат Ахметов", "azamat@mail.com", 1L));
        participants.add(new Participant(counter++, "Маржан Сәбитова", "marzhan@mail.com", 2L));
        participants.add(new Participant(counter++, "Ербол Назаров", "erbol@mail.com", 3L)); // 4-ші қосымша
    }

    // Барлық қатысушылар
    @GetMapping
    public List<Participant> getAllParticipants() {
        return participants;
    }

    // ID бойынша
    @GetMapping("/{id}")
    public Participant getParticipantById(@PathVariable Long id) {
        for (Participant p : participants) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // Жаңа қатысушы қосу
    @PostMapping
    public Participant createParticipant(@RequestBody Participant participant) {
        participant.setId(counter++);
        participants.add(participant);
        return participant;
    }

    // Қатысушыны жаңарту
    @PutMapping("/{id}")
    public Participant updateParticipant(@PathVariable Long id, @RequestBody Participant updatedParticipant) {
        for (Participant p : participants) {
            if (p.getId().equals(id)) {
                p.setFullName(updatedParticipant.getFullName());
                p.setEmail(updatedParticipant.getEmail());
                p.setEventId(updatedParticipant.getEventId());
                return p;
            }
        }
        return null;
    }

    // Қатысушыны жою
    @DeleteMapping("/{id}")
    public String deleteParticipant(@PathVariable Long id) {
        participants.removeIf(p -> p.getId().equals(id));
        return "Қатысушы ID " + id + " жойылды";
    }

    // Оқиға бойынша қатысушылар
    @GetMapping("/event/{eventId}")
    public List<Participant> getParticipantsByEventId(@PathVariable Long eventId) {
        List<Participant> result = new ArrayList<>();
        for (Participant p : participants) {
            if (p.getEventId() != null && p.getEventId().equals(eventId)) {
                result.add(p);
            }
        }
        return result;
    }
}