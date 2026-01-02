package com.habitconnect.habitconnect.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.habitconnect.habitconnect.Habit;
import com.habitconnect.habitconnect.repository.HabitRepository;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    private final HabitRepository habitRepository;
    
    public HabitController(HabitRepository habitRepository) {
        this.habitRepository = habitRepository;
    }

 // CREATE
    @PostMapping
    public Habit createHabit(@RequestBody Habit habit) {
        if (habit.getCreatedAt() == null) {
            habit.setCreatedAt(LocalDateTime.now());
        }
        return habitRepository.save(habit);
    }

    // READ (all)
    @GetMapping
    public List<Habit> getAllHabits() {
        return habitRepository.findAll();
    }

    // READ (by habitId)
    @GetMapping("/{habitId}")
    public Habit getHabitById(@PathVariable Long habitId) {
        return habitRepository.findById(habitId)
                .orElseThrow(() -> new RuntimeException("Habit not found: " + habitId));
    }
    
 // READ (by userId)
    @GetMapping("/user/{userId}")
    public List<Habit> getHabitsByUserId(@PathVariable Long userId) {
        return habitRepository.findByUserId(userId);
    }
    
    @GetMapping("/habits/search")
    public List<Habit> searchByTag(@RequestParam String tag) {
        return habitRepository.findByTagsContaining("#" + tag);
    }


    // UPDATE
    @PutMapping("/{id}")
    public Habit updateHabit(@PathVariable Long id, @RequestBody Habit req) {
        Habit h = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found: " + id));

        h.setHabitName(req.getHabitName());
        h.setHabitFrequency(req.getHabitFrequency());

        return habitRepository.save(h);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteHabit(@PathVariable Long id) {
        habitRepository.deleteById(id);
    }
}
