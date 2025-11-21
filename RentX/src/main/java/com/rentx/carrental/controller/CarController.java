package com.rentx.carrental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.CarCategory;
import com.rentx.carrental.service.CarService;

@RestController
public class CarController {
	@Autowired	
	private CarService carService;
	@GetMapping("/car")
public List<Car> getAllCars(){
	return carService.findAllCars();
	
}
	@GetMapping("/car/id/{carId}")
	public Car getCarById(@PathVariable Long carId) {
		return carService.findCarbyId(carId);
		
	}
	@GetMapping("/car/{category}")
	 public List<Car> findCarByCategory(@PathVariable CarCategory category){
		return carService.findByCategory(category);
		 
	 }
	
	public List<Car> addCars(@RequestBody List<Car> cars){
		return carService.addCars(cars);
		
	}
	@PatchMapping("/car/{carId}")
	public Car updateCarAvailability(@PathVariable Long carId,@RequestBody boolean available) {
		return carService.updateCarAvailability(carId,available);
		
	}
	
	@DeleteMapping("/car/{carId}")
	public Car deleteCar(@PathVariable Long carId) {
		return carService.deleteCar(carId);
		
	}
	
	
	
	
	
	
	
}
