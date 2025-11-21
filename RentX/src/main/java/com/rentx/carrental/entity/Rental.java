package com.rentx.carrental.entity;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Rental {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
private Long rentalId;
private LocalDate startDate ;
private LocalDate endDate ;
private Double totalPrice;
@Enumerated(EnumType.ORDINAL)
private RentalStatus status;
@ManyToOne
@JoinColumn(name="car_id")
@Autowired
private Car car;
@Autowired
@ManyToOne
@JoinColumn(name="customer_id")
private Customer customer;
}
