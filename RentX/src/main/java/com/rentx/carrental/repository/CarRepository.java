package com.rentx.carrental.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.CarCategory;
import com.rentx.carrental.entity.Rental;
@Repository
public interface CarRepository  extends JpaRepository<Car, Long>{

	List<Car> findByAvailableTrue();

	List<Car> findByCategory(CarCategory category);

	List<Car> findByActiveTrue();





}

