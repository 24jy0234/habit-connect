package com.habitconnect.habitconnect;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(
    name = "h_friends",
    uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "friendUserId"})
)
public class Friend {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="friendId")
    private Long friendId;

    @Column(name="userId", nullable=false)
    private Long userId;

    @Column(name="friendUserId", nullable=false)
    private Long friendUserId;

    @Column(name="createdAt", nullable=false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Friend() {}

    public Long getFriendId() { return friendId; }
    public void setFriendId(Long friendId) { this.friendId = friendId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getFriendUserId() { return friendUserId; }
    public void setFriendUserId(Long friendUserId) { this.friendUserId = friendUserId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
