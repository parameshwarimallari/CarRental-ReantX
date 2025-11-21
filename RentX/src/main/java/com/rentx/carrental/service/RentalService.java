package com.rentx.carrental.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.Customer;
import com.rentx.carrental.entity.Rental;
import com.rentx.carrental.entity.RentalStatus;
import com.rentx.carrental.exception.InvalidDateException;
import com.rentx.carrental.exception.ResourceNotFound;
import com.rentx.carrental.exception.ResourceNotFoundException;
import com.rentx.carrental.repository.CarRepository;
import com.rentx.carrental.repository.CustomerRepository;
import com.rentx.carrental.repository.RentalRepository;

@Service
public class RentalService {
	@Autowired
	private RentalRepository rentalRepo;
	@Autowired
	private CustomerRepository cusRepo;
	@Autowired
	private CarRepository carRepo;

//calculatepricefor rental booking
	public Double calculatePrice(Long carId, LocalDate startDate, LocalDate endDate) {
		Car car = carRepo.findById(carId).get();
		Double rate = car.getDailyRate();

		Long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
		return days * rate;

	}

//	bookCar

	public Rental bookCar(Long carId, Long CustomerId, LocalDate startDate, LocalDate endDate) {
		Car car = carRepo.findById(carId).orElseThrow(() -> new ResourceNotFound("car id not found"));
		Customer customer = cusRepo.findById(CustomerId).orElseThrow(() -> new ResourceNotFound("customer not found"));
		isvalidDate(car, startDate, endDate, carId);
		if (!hasDateConflict(car, startDate, endDate)) {
			throw new InvalidDateException("Car already booked for these dates");
		}
		;
		Double totalPrice = this.calculatePrice(carId, startDate, endDate);
		Rental rental = new Rental();
		rental.setStatus(RentalStatus.BOOKED);
		rental.setStartDate(startDate);
		rental.setEndDate(endDate);
		rental.setTotalPrice(totalPrice);
		rental.setCustomer(customer);
		rental.setCar(car);
		rentalRepo.save(rental);
		return rental;
	}
//	checkDateConflict()
	private boolean hasDateConflict(Car car, LocalDate startDate, LocalDate endDate) {
		List<Rental> list = rentalRepo.findOverlappingRentals(car, startDate, endDate);
		return list.isEmpty();

	}

	public void isvalidDate(Car car, LocalDate startDate, LocalDate endDate, Long carId) {
		if (startDate.isBefore(LocalDate.now())) {
			throw new InvalidDateException("Start date cannot be in past");
		}
		if (endDate.isBefore(startDate)) {
			throw new InvalidDateException("End date must be after start date");
		}
		if (!car.getAvailable()) {
			throw new InvalidDateException("Car is not available");
		}
	}
//	check upon methods wrong

//	pickupCar()
	public Rental pickupCar(Long rentalId) {
		
		Rental rental=rentalRepo.findById(rentalId).orElseThrow(()->new ResourceNotFoundException("Rental not found"));
		if(rental.getStatus()==RentalStatus.BOOKED) {
			rental.setStatus(RentalStatus.ACTIVE);
			return rentalRepo.save(rental);
		}
		else{
			 throw new InvalidDateException("Cannot pickup - rental status is " + rental.getStatus());
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
//	returnCar()
	
	public Rental returnCar(Long rentalId) {
		Rental rental=rentalRepo.findById(rentalId).orElseThrow(()->new ResourceNotFound("Rental not found") );
		if(rental.getStatus()==RentalStatus.ACTIVE) {
			rental.setStatus(RentalStatus.COMPLETED);
			return rentalRepo.save(rental);
		}else {
			 throw new InvalidDateException("Cannot return car - rental status is " + rental.getStatus());
		}
	}
	
	
//	getCustomerRentals()
	public List<Rental> getCustomerRentals (Long customerId){
		return rentalRepo.findByCustomerId(customerId);
	}
	
//	findRentalById()
	public  Rental findRentalById(Long rentalId) {
		return rentalRepo.findById(rentalId).orElseThrow(()->new ResourceNotFound("Rental Not Found") );
	}

	
//	cancelRental()

	public Rental cancelRental(Long rentalId) {
		Rental rental=rentalRepo.findById(rentalId).orElseThrow(()->new ResourceNotFound("Rental Not Found"));
		if(rental.getStatus()==RentalStatus.BOOKED) {
			rental.setStatus(RentalStatus.CANCELLED);
			return rentalRepo.save(rental);
		}else {
			 throw new InvalidDateException("Cannot cancel car - rental status is " + rental.getStatus());
		}
	}
	
	
	
//	getAllRentals() (admin)
	public List<Rental> getAllRentals(){
		return rentalRepo.findAll();
	}
	
	
//	findActiveRentals()
	public List<Rental> findActiveRentals(){
		 return  rentalRepo.findByStatus(RentalStatus.ACTIVE);
	}
	
//	calculateRefund
	
	
	
	




//	updateRental()
//	deleteRental()

}
