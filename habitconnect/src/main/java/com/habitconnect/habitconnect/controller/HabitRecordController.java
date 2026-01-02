package com.habitconnect.habitconnect.controller;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.habitconnect.habitconnect.HabitRecord;
import com.habitconnect.habitconnect.service.HabitRecordService;

@RestController
@RequestMapping("/api/checkin")
public class HabitRecordController {

    private final HabitRecordService recordService;

    public HabitRecordController(HabitRecordService recordService) {
        this.recordService = recordService;
    }

    @PostMapping("/{habitId}")
    public HabitRecord checkInToday(
            @PathVariable Long habitId,
            @RequestParam Long userId
    ) {
        return recordService.checkInToday(habitId, userId);
    }

    @DeleteMapping("/{habitId}")
    public ResponseEntity<Void> undoCheckIn(
            @PathVariable Long habitId,
            @RequestParam Long userId,
            @RequestParam(required = false) LocalDate date
    ) {
        boolean deleted = recordService.undoCheckIn(habitId, userId, date);

        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{habitId}/streak")
    public int getStreak(
            @PathVariable Long habitId,
            @RequestParam Long userId
    ) {
        return recordService.calculateStreak(habitId, userId);
    }
}
