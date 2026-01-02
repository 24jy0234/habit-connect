package com.habitconnect.habitconnect;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
  name = "h_habit_records",
  uniqueConstraints = @UniqueConstraint(columnNames = {"habitId", "date"})
)
public class HabitRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="recordId")
    private Long recordId;

    @Column(name="habitId", nullable=false)
    private Long habitId;

    @Column(name="userId", nullable=false)
    private Long userId;

    @Column(name="date", nullable=false)
    private LocalDate date;

    // Use primitive boolean so it never becomes null
    @Column(name="done", nullable=false)
    private boolean done = true;

    public HabitRecord() {}

    public Long getRecordId() { return recordId; }
    public void setRecordId(Long recordId) { this.recordId = recordId; }

    public Long getHabitId() { return habitId; }
    public void setHabitId(Long habitId) { this.habitId = habitId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
}
