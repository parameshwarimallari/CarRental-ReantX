package com.rentx.carrental.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rentx.carrental.dto.RegisterRequest;
import com.rentx.carrental.entity.Customer;
import com.rentx.carrental.entity.Role;
import com.rentx.carrental.entity.User;
import com.rentx.carrental.exception.EmailAlreadyExistsException;
import com.rentx.carrental.exception.InvalidRequestException;
import com.rentx.carrental.exception.ResourceNotFound;
import com.rentx.carrental.exception.UserAlreadyExistException;
import com.rentx.carrental.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepo;
	@Autowired
	private PasswordEncoder passwordEncoder;

	public User registerCustomer(RegisterRequest request) {
		if (userRepo.existsByEmail(request.getEmail())) {
			throw new EmailAlreadyExistsException(request.getEmail() + " already exist");
		}
		if (userRepo.existsByUsername(request.getUsername())) {
			throw new UserAlreadyExistException(request.getUsername() + " Already exist");
		} else {
			Customer customer = new Customer();
			customer.setFirstName(request.getFirstName());
			customer.setLastName(request.getLastName());
			customer.setPhone(request.getPhone());
			customer.setDriverLicenseNumber(request.getDriverLicenseNumber());
			customer.setDriverLicensePhotoPath(request.getDriverLicensePhotoPath());
			User user = new User();
			user.setUsername(request.getUsername());
			String encryptPassword = passwordEncoder.encode(request.getPassword());
			user.setPassword(encryptPassword);
			user.setRole(Role.CUSTOMER);
			user.setCustomer(customer);
			user.setEmail(request.getEmail());
			user.setCreateDate(LocalDate.now());
			return userRepo.save(user);

		}

	}

//	public User registerAdmin(RegisterRequest request) {
//		if (userRepo.existsByEmail(request.getEmail())) {
//			throw new EmailAlreadyExistsException(request.getEmail() + " already exist");
//		}
//		if (userRepo.existsByUsername(request.getUsername())) {
//			throw new UserAlreadyExistException(request.getUsername() + " Already exist");
//		} else {
//			User user = new User();
//			user.setUsername(request.getUsername());
//
//			String encodedPassword = passwordEncoder.encode(request.getPassword());
//			user.setPassword(encodedPassword);
//			user.setCreateDate(LocalDate.now());
//			user.setEmail(request.getEmail());
//			user.setRole(Role.ADMIN);
//			return userRepo.save(user);
//		}
//
//	}

	public User requestAdminRole(Long userId) {
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFound("User not found with id "+userId));
		if(user.getRole()==Role.ADMIN) {
			 throw new InvalidRequestException("User is already an admin");
		}if (user.isAdminRequestPending()) {
	        throw new InvalidRequestException("Admin request already pending");
	    }
			user.setAdminRequestPending(true);
		
		return userRepo.save(user);
	}

	public User approveAdminRequest(Long userId) {
		User user=userRepo.findById(userId).orElseThrow(()->new InvalidRequestException("user not found"));
		if(user.isAdminRequestPending()) {
			user.setRole(Role.ADMIN);
			user.setAdminRequestPending(false);
		}
		return userRepo.save(user);
	}
}


























