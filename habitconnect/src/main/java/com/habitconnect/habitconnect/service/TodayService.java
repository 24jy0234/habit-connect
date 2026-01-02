package com.habitconnect.habitconnect.service;

import java.time.LocalDate;
import java.util.*;

import org.springframework.stereotype.Service;

import com.habitconnect.habitconnect.Habit;
import com.habitconnect.habitconnect.HabitRecord;
import com.habitconnect.habitconnect.dto.TodayHabitDto;
import com.habitconnect.habitconnect.repository.HabitRecordRepository;
import com.habitconnect.habitconnect.repository.HabitRepository;

@Service
public class TodayService {

    private final HabitRepository habitRepo;
    private final HabitRecordRepository recordRepo;

    public TodayService(HabitRepository habitRepo, HabitRecordRepository recordRepo) {
        this.habitRepo = habitRepo;
        this.recordRepo = recordRepo;
    }

    public List<TodayHabitDto> getTodayHabits(Long userId) {
        LocalDate today = LocalDate.now();

     // 1) get all habits for user
        List<Habit> habits = habitRepo.findByUserId(userId);
     // 2) get all records for user (desc)
        List<HabitRecord> records = recordRepo.findByUserIdOrderByDateDesc(userId);

     // 3) group record dates by habitId
        
        //habitToDates = { 1 ->{2025-01-01, 2025-01-02}, 2 ->{2025-01-02} 
        //Key = habitId
        //Value = set of done dates for that habit
        Map<Long, Set<LocalDate>> habitToDates = new HashMap<>();
        for (HabitRecord r : records) {
            if (r.isDone()) {
                habitToDates
                    .computeIfAbsent(r.getHabitId(), k -> new HashSet<>())
                    .add(r.getDate());
            }
        }

        List<TodayHabitDto> result = new ArrayList<>();

        for (Habit h : habits) {
            Long habitId = h.getHabitId();
            Set<LocalDate> doneDates =
                    habitToDates.getOrDefault(habitId, Collections.emptySet());

            boolean doneToday = doneDates.contains(today);
            int streak = calcStreak(doneDates, today);

            result.add(new TodayHabitDto(
                    habitId,
                    h.getHabitName(),
                    doneToday,
                    streak
            ));
        }

        return result;
    }

    private int calcStreak(Set<LocalDate> doneDates, LocalDate startDay) {
        int streak = 0;
        LocalDate d = startDay;
        while (doneDates.contains(d)) {
            streak++;
            d = d.minusDays(1);
        }
        return streak;
    }
}
