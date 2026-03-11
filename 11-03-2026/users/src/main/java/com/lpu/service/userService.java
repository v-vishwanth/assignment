package com.lpu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.Repository.userRepository;
import com.lpu.entity.usersEntity;

@Service
public class userService {
	@Autowired
	private userRepository userrepository;
	
	public usersEntity save(usersEntity user) {
		return userrepository.save(user);
	}
	
	public usersEntity getUser(int id) {
		usersEntity user = userrepository.findById(id).orElse(null);
		return user;
	}
}
