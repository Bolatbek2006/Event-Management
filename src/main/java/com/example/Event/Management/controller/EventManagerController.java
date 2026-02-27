package com.example.Event.Management.controller;

import com.example.Event.Management.model.EventManager;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/managers")
public class EventManagerController {

    private List<EventManager> managers = new ArrayList<>();
    private Long counter = 1L;

    // Бастапқы деректер - 3 менеджер
    public EventManagerController() {
        managers.add(new EventManager(counter++, "Айдар Кәрімов", "+77011234567", "IT"));
        managers.add(new EventManager(counter++, "Гүлнәр Серікова", "+77027654321", "HR"));
        managers.add(new EventManager(counter++, "Бауыржан Нұрланұлы", "+77019876543", "Marketing"));
    }

    // Барлық менеджерлер
    @GetMapping
    public List<EventManager> getAllManagers() {
        return managers;
    }

    // ID бойынша
    @GetMapping("/{id}")
    public EventManager getManagerById(@PathVariable Long id) {
        for (EventManager m : managers) {
            if (m.getId().equals(id)) {
                return m;
            }
        }
        return null;
    }

    // Жаңа менеджер қосу
    @PostMapping
    public EventManager createManager(@RequestBody EventManager manager) {
        manager.setId(counter++);
        managers.add(manager);
        return manager;
    }

    // Менеджерді жаңарту
    @PutMapping("/{id}")
    public EventManager updateManager(@PathVariable Long id, @RequestBody EventManager updatedManager) {
        for (EventManager m : managers) {
            if (m.getId().equals(id)) {
                m.setFullName(updatedManager.getFullName());
                m.setPhone(updatedManager.getPhone());
                m.setDepartment(updatedManager.getDepartment());
                return m;
            }
        }
        return null;
    }

    // Менеджерді жою
    @DeleteMapping("/{id}")
    public String deleteManager(@PathVariable Long id) {
        managers.removeIf(m -> m.getId().equals(id));
        return "Менеджер ID " + id + " жойылды";
    }

    // Бөлім бойынша менеджерлер
    @GetMapping("/department/{department}")
    public List<EventManager> getManagersByDepartment(@PathVariable String department) {
        List<EventManager> result = new ArrayList<>();
        for (EventManager m : managers) {
            if (m.getDepartment() != null && m.getDepartment().equalsIgnoreCase(department)) {
                result.add(m);
            }
        }
        return result;
    }
}