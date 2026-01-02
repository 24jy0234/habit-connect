package com.habitconnect.habitconnect.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.habitconnect.habitconnect.HabitRecord;

public interface HabitRecordRepository extends JpaRepository<HabitRecord, Long> {
	Optional<HabitRecord> findByHabitIdAndUserIdAndDate(
            Long habitId, Long userId, LocalDate date);

    List<HabitRecord> findByHabitIdAndUserIdOrderByDateDesc(
            Long habitId, Long userId);
    
    // ✅to build "today view" efficiently
    List<HabitRecord> findByUserIdOrderByDateDesc(Long userId);
}
