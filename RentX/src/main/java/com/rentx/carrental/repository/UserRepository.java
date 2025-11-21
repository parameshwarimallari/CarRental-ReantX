package com.rentx.carrental.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentx.carrental.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	 Optional<User> findByUsername(String username);
	    Boolean existsByUsername(String username);
		boolean existsByEmail(String email);
		
}
