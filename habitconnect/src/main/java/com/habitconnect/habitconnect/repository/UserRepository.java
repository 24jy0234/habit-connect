package com.habitconnect.habitconnect.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.habitconnect.habitconnect.User;

public interface UserRepository extends JpaRepository<User, Long> {
	List<User> findByUsernameContainingIgnoreCase(String username);

}

