package com.rentx.carrental.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rentx.carrental.entity.Customer;
import com.rentx.carrental.service.CustomerService;
@RestController
public class CustomerController {

	@Autowired
	private CustomerService cusSevice;

	@PostMapping("/customer")
	public Customer registerUser(@RequestBody Customer customer) {
		
		return cusSevice.registerUser(customer);
		
	}
	@GetMapping("/customer/{id}")
	public Customer findCustomerById(@PathVariable Long id) {
		
		return cusSevice. findCustomerById(id);
		
	}
	@GetMapping("/customer")
	public List<Customer> getAllCustomers(){
		return cusSevice.getAllCustomers();
	}
	
}
