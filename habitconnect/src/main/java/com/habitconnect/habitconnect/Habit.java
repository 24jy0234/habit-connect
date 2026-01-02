package com.habitconnect.habitconnect;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="h_habits")
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="habitId")
    private Long habitId;

    @Column(name="userId", nullable=false)
    private Long userId;

    @Column(name="habitName", nullable=false, length=120)
    private String habitName;

    @Column(name="habitFrequency", nullable=false, length=20)
    private String habitFrequency; // "daily" "weekly" "monthly"

    @Column(name="createdAt")
    private LocalDateTime createdAt;
    
    @Column(name="tags")
    private String tags;
    
    public Habit() {}

    public Long getHabitId() { return habitId; }
    public void setHabitId(Long habitId) { this.habitId = habitId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getHabitName() { return habitName; }
    public void setHabitName(String habitName) { this.habitName = habitName; }

    public String getHabitFrequency() { return habitFrequency; }
    public void setHabitFrequency(String habitFrequency) { this.habitFrequency = habitFrequency; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
}
