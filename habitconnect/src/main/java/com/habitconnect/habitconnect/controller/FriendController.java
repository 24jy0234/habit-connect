package com.habitconnect.habitconnect.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.habitconnect.habitconnect.Friend;
import com.habitconnect.habitconnect.User;
import com.habitconnect.habitconnect.dto.FriendDto;
import com.habitconnect.habitconnect.service.FriendService;

@RestController
@RequestMapping("/api")
public class FriendController {

    private final FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    // GET /api/users/search?username=Mya
    @GetMapping("/users/search")
    public List<User> searchUsers(@RequestParam String username) {
        return friendService.searchUsers(username);
    }

    // POST /api/friends?userId=1&friendUserId=2
    @PostMapping("/friends")
    public ResponseEntity<String> addFriend(
            @RequestParam Long userId,
            @RequestParam Long friendUserId
    ) {
        String msg = friendService.addFriend(userId, friendUserId);

        if ("Cannot add yourself.".equals(msg)) {
            return ResponseEntity.badRequest().body(msg);
        }
        return ResponseEntity.ok(msg);
    }

    // GET /api/friends?userId=1
    @GetMapping("/friends")
    public List<FriendDto> listFriends(@RequestParam Long userId) {
        return friendService.listFriends(userId);
    }


    // DELETE /api/friends?userId=1&friendUserId=2
    @DeleteMapping("/friends")
    public ResponseEntity<Void> removeFriend(
            @RequestParam Long userId,
            @RequestParam Long friendUserId
    ) {
        friendService.removeFriend(userId, friendUserId);
        return ResponseEntity.noContent().build();
    }
}
