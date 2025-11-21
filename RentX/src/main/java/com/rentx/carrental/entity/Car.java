package com.rentx.carrental.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@Data
@AllArgsConstructor
@Entity
public class Car {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long carId;
private  String licensePlate;
private String brand;
private String model;
private Integer year;
private String color;
private Double dailyRate;
private Boolean available;
private Boolean active;
@Enumerated(EnumType.STRING)
private CarCategory category;



}
