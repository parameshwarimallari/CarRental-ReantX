package com.rentx.carrental.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.CarCategory;
import com.rentx.carrental.entity.Rental;
import com.rentx.carrental.repository.CarRepository;
import com.rentx.carrental.repository.RentalRepository;

@Service
public class CarService {
	@Autowired
	private CarRepository repo;
	@Autowired
	private RentalRepository rental;

	public List<Car> findAllCars() {
		return repo.findByActiveTrue();

	}

	public List<Car> findAvailableCars() {
		return repo.findByAvailableTrue();
	}
	

	public List<Car> findByCategory(CarCategory category) {
		return repo.findByCategory(category);

	}

	public Car findCarbyId(Long carId) {
		return repo.findById(carId).get();

	}

	public List<Car> searchCars(LocalDate startDate, LocalDate endDate, CarCategory category) {

		List<Car> cars = repo.findByCategory(category);
		List<Car> serachResult = new ArrayList<>();
		for (Car car : cars) {
			if (car.getAvailable() == true && hasDateConflict(car, startDate, endDate)) {
				serachResult.add(car);
			}
		}

		return serachResult;

	}

	private boolean hasDateConflict(Car car, LocalDate startDate, LocalDate endDate) {
		List<Rental>conflicts=rental.findOverlappingRentals(car,startDate,endDate);
		
		return conflicts.isEmpty();
	}
	
	public List<Car> addCars(List<Car> cars){
		return repo.saveAll(cars);
		
	}

	public Car updateCarAvailability(Long carId, boolean available) {
		Car car=repo.findById(carId).get();
		car.setAvailable(available);
		return repo.save(car);
	}

	public Car deleteCar(Long carId) {
		Car car=repo.findById(carId).get();
		car.setActive(false);
		return repo.save(car);
	}

	
}

































