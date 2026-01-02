package com.habitconnect.habitconnect.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.habitconnect.habitconnect.HabitRecord;
import com.habitconnect.habitconnect.repository.HabitRecordRepository;

@Service
public class HabitRecordService {

    private final HabitRecordRepository recordRepo;

    public HabitRecordService(HabitRecordRepository recordRepo) {
        this.recordRepo = recordRepo;
    }

    // check-in today
    public HabitRecord checkInToday(Long habitId, Long userId) {
        LocalDate today = LocalDate.now();

        return recordRepo.findByHabitIdAndUserIdAndDate(habitId, userId, today)
                .orElseGet(() -> {
                    HabitRecord r = new HabitRecord();
                    r.setHabitId(habitId);
                    r.setUserId(userId);
                    r.setDate(today);
                    r.setDone(true);
                    return recordRepo.save(r);
                });
    }

    // undo check-in
    public boolean undoCheckIn(Long habitId, Long userId, LocalDate date) {
        LocalDate targetDate = (date != null) ? date : LocalDate.now();

        return recordRepo.findByHabitIdAndUserIdAndDate(habitId, userId, targetDate)
                .map(r -> {
                    recordRepo.delete(r);
                    return true;
                })
                .orElse(false);
    }

    // streak calculation (reusable)
    public int calculateStreak(Long habitId, Long userId) {
        List<HabitRecord> records =
                recordRepo.findByHabitIdAndUserIdOrderByDateDesc(habitId, userId);

        Set<LocalDate> doneDates = new HashSet<>(); //Why Set? Fast lookup (contains),No duplicates
        for (HabitRecord r : records) {
            if (r.isDone()) {
                doneDates.add(r.getDate());
            }
        }

        int streak = 0;
        LocalDate d = LocalDate.now();
        while (doneDates.contains(d)) {
            streak++;
            d = d.minusDays(1);
        }
        return streak;
    }
}
