package com.rentx.carrental.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rentx.carrental.dto.RegisterRequest;
import com.rentx.carrental.entity.User;
import com.rentx.carrental.service.AuthService;

@RestController
public class AuthController {
	@Autowired
	private AuthService authService;

	@PostMapping("/auth/register/customer")
	public User registerCustomer(@RequestBody RegisterRequest request) {
		return authService.registerCustomer(request);
	}

//	@PostMapping("/auth/register/admin")
//
//	public User registerAdmin(@RequestBody RegisterRequest request) {
//		return authService.registerAdmin(request);
//	}
@PostMapping("/auth/request-admin")
	public User requestAdmin(@RequestBody Long id) {
		return authService.requestAdminRole(id);
		
	}
	@PutMapping("/admin/approve/{userId}")
	public User approveAdminRequest(@PathVariable Long userId) {
		return authService.approveAdminRequest(userId);

	}

}
