package com.rentx.carrental;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.CarCategory;
import com.rentx.carrental.service.CarService;

@SpringBootApplication
public class RentXApplication {
	
	public static void main(String[] args) {
		
		SpringApplication.run(RentXApplication.class, args);
	}
//	@Bean
//	public CommandLineRunner testCarService(CarService carService) {
//	    return args -> {
//	        List<Car> availableCars = carService.searchCars(
//	            LocalDate.of(2024, 1, 12),
//	            LocalDate.of(2024, 1, 14), 
//	            CarCategory.ECONOMY
//	        );
//	        System.out.println("Available cars: " + availableCars.size());
//	    };
//	}
	

}
