package com.paypal.service;

import java.util.List;
import java.util.Optional;


import com.paypal.entity.User;



public interface UserService {
	User createUser(User user);
	
	Optional<User> getUserById(Long id);
	
	List<User> getAllUsers();
}
