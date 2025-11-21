package com.rentx.carrental.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rentx.carrental.entity.Rental;
import com.rentx.carrental.service.RentalService;

@RestController
public class RentalController {
	@Autowired
	private RentalService rentalService;

	@GetMapping("rental/calculate-price")
	public Double calculatePrice(@RequestParam Long carId,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
		return rentalService.calculatePrice(carId, startDate, endDate);
	}

	@PostMapping("/rental/{carId}/{customerId}/{startDate}/{endDate}")
	public Rental bookCar(@PathVariable Long carId, @PathVariable Long customerId,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
			@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
		return rentalService.bookCar(carId, customerId, startDate, endDate);
	}

	@PutMapping("/rental/{rentalId}/pickup")
	public Rental pickupCar(@PathVariable Long rentalId) {
		return rentalService.pickupCar(rentalId);

	}
	
	@PutMapping("/rental/{rentalId}/return")
	public Rental returnCar(@PathVariable Long rentalId) {
		return rentalService.returnCar(rentalId);
	}
	@GetMapping("/rental/getCustomerRentals/{customerId}")
	public List<Rental> getCustomerRentals(@PathVariable Long customerId){
		return rentalService.getCustomerRentals(customerId);
		
	}
	@GetMapping("rental/{rentalId}/findRentalById")
	public Rental findRentalById(@PathVariable Long rentalId) {
		return rentalService.findRentalById(rentalId);
	}
	
	@GetMapping("rental/getAllRentals")
	public List<Rental> getAllRentals(){
		return  rentalService.getAllRentals();
	}
	
	@GetMapping("/rental/findActiveRentals")
	public List<Rental> findActiveRentals(){
		return rentalService.findActiveRentals();
		
	}
}















