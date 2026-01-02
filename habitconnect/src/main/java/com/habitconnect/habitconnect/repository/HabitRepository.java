package com.habitconnect.habitconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.habitconnect.habitconnect.Habit;

public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByUserId(Long userId);
    List<Habit> findByTagsContaining(String tag);

}
