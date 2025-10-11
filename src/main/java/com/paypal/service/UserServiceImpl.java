package com.paypal.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.paypal.entity.User;
import com.paypal.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	private UserRepository userRepository;
	
	public UserServiceImpl(UserRepository userRepository) {
	    this.userRepository = userRepository;
	}

	@Override
	public User createUser(User user) {
		
		return (User) userRepository.save(user);
	}

	@Override
	public Optional<User> getUserById(Long id) {
		// TODO Auto-generated method stub
		return userRepository.findById(id);
	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}
	
}
