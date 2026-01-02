package com.habitconnect.habitconnect.dto;

public class FriendDto {

    private Long userId;
    private String username;

    public FriendDto(Long userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}
