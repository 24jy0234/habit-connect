package com.habitconnect.habitconnect.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.habitconnect.habitconnect.User;
import com.habitconnect.habitconnect.repository.UserRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.habitconnect.habitconnect.dto.TodayHabitDto;
import com.habitconnect.habitconnect.service.TodayService;

@RestController
@RequestMapping("/api/users")
public class TodayController {

    private final TodayService todayService;

    public TodayController(TodayService todayService) {
        this.todayService = todayService;
    }

    @GetMapping("/{userId}/today")
    public List<TodayHabitDto> getTodayHabits(@PathVariable Long userId) {
        return todayService.getTodayHabits(userId);
    }
}
