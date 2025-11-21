package com.rentx.carrental.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import com.rentx.carrental.exception.ResourceNotFound;
import com.rentx.carrental.repository.UserRepository;

@Service
public class UserDetailsServiceImpl  implements UserDetailsService{
	@Autowired
private UserRepository userRepo;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		com.rentx.carrental.entity.User user=userRepo.findByUsername(username).orElseThrow(()->new ResourceNotFound(username +" INVALID"));
		
		
		return org.springframework.security.core.userdetails.User.builder()
				.password(user.getPassword())
				.username(user.getUsername())
				.roles(user.getRole().name())
				.build();
	}

}
