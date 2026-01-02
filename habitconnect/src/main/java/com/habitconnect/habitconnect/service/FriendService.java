package com.habitconnect.habitconnect.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.habitconnect.habitconnect.Friend;
import com.habitconnect.habitconnect.User;
import com.habitconnect.habitconnect.dto.FriendDto;
import com.habitconnect.habitconnect.repository.FriendRepository;
import com.habitconnect.habitconnect.repository.UserRepository;

@Service
public class FriendService {

    private final FriendRepository friendRepo;
    private final UserRepository userRepo;

    public FriendService(FriendRepository friendRepo, UserRepository userRepo) {
        this.friendRepo = friendRepo;
        this.userRepo = userRepo;
    }

    public List<User> searchUsers(String username) {
        return userRepo.findByUsernameContainingIgnoreCase(username);
    }

    public String addFriend(Long userId, Long friendUserId) {
        if (userId.equals(friendUserId)) {
            return "Cannot add yourself.";
        }

        boolean exists = friendRepo.findByUserIdAndFriendUserId(userId, friendUserId).isPresent();
        if (exists) {
            return "Already friends.";
        }

        Friend f = new Friend();
        f.setUserId(userId);
        f.setFriendUserId(friendUserId);
        friendRepo.save(f);

        return "Friend added.";
    }

    public List<FriendDto> listFriends(Long userId) {
    	List<FriendDto> result = new ArrayList<>();

    	List<Friend> friends = friendRepo.findByUserId(userId);

    	for (Friend f : friends) {

    	    // find the User using friendUserId
    	    User u = userRepo.findById(f.getFriendUserId())
    	            .orElseThrow(() -> new RuntimeException("User not found"));

    	    // create DTO
    	    FriendDto dto = new FriendDto(
    	            u.getUserId(),
    	            u.getUsername()
    	    );

    	    result.add(dto);
    	}

    	return result;

    }

    public void removeFriend(Long userId, Long friendUserId) {
        friendRepo.deleteByUserIdAndFriendUserId(userId, friendUserId);
    }
}
