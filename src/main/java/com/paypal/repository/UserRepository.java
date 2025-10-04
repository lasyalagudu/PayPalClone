package com.paypal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.paypal.entity.User;

public interface UserRepository extends JpaRepository {
	Optional<User> findByEmail(String email);
}
