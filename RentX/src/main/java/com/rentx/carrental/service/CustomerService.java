package com.rentx.carrental.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentx.carrental.entity.Customer;
import com.rentx.carrental.exception.EmailAlreadyExistsException;
import com.rentx.carrental.exception.InvalidLicenseException;
import com.rentx.carrental.exception.ResourceNotFoundException;
import com.rentx.carrental.repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository cusRepo;

	public Customer registerUser(Customer customer)  {

		if (!isLicenseValid(customer.getDriverLicenseNumber())) {
			throw new InvalidLicenseException("Invalid License");

		}
//		if (isEmailExist(customer.getEmail())) {
//			throw new EmailAlreadyExistsException("Email already exist");
//		}

		return cusRepo.save(customer);

	}

//emailvalidationclass
	private boolean isEmailExist(String email) {
		return cusRepo.existsByEmail(email);
	}

//license validation class first 2 wouldbe letter another 14 will be digits in india
	private boolean isLicenseValid(String driverLicenseNumber) {
		if (driverLicenseNumber.length() != 16 || !Character.isAlphabetic(driverLicenseNumber.charAt(0))
				|| !Character.isAlphabetic(driverLicenseNumber.charAt(1)))
			return false;
		for (int i = 2; i < driverLicenseNumber.length(); i++) {
			char value = driverLicenseNumber.charAt(i);
			if ((!Character.isDigit(value)))
				return false;

		}
		return true;
	}

	public Customer findCustomerById(Long id)  {
		
		return cusRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Customer not found") );
	}

	
	public List<Customer> getAllCustomers() {
		return cusRepo.findAll();
	}
}
