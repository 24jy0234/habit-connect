package com.habitconnect.habitconnect.dto;

public class TodayHabitDto {
    private Long habitId;
    private String habitName;
    private boolean doneToday;
    private int streak;

    public TodayHabitDto() {}

    public TodayHabitDto(Long habitId, String habitName, boolean doneToday, int streak) {
        this.habitId = habitId;
        this.habitName = habitName;
        this.doneToday = doneToday;
        this.streak = streak;
    }

    public Long getHabitId() { return habitId; }
    public void setHabitId(Long habitId) { this.habitId = habitId; }

    public String getHabitName() { return habitName; }
    public void setHabitName(String habitName) { this.habitName = habitName; }

    public boolean isDoneToday() { return doneToday; }
    public void setDoneToday(boolean doneToday) { this.doneToday = doneToday; }

    public int getStreak() { return streak; }
    public void setStreak(int streak) { this.streak = streak; }
}
