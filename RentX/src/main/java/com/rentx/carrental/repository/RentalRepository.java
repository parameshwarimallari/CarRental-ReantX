package com.rentx.carrental.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rentx.carrental.entity.Car;
import com.rentx.carrental.entity.Rental;
import com.rentx.carrental.entity.RentalStatus;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {
@Query("SELECT r FROM Rental r \r\n"
		+ "WHERE \r\n"
		+ "r.car = :car \r\n"
		+ "AND r.status IN (0, 1) \r\n"
		+ "AND (r.startDate <= :endDate AND r.endDate >= :startDate)")
	List<Rental> findOverlappingRentals(@Param("car") Car car,@Param("startDate") LocalDate startDate, @Param("endDate")LocalDate endDate);

@Query("SELECT r FROM Rental r where r.customer.id=:customerId")
List<Rental> findByCustomerId(@Param("customerId") Long customerId);

List<Rental> findByStatus(RentalStatus active);


//@Query("SELECT r from Rental r where r.rental.id=:rentalId")
//Optional<Rental> findByRentalId(@Param("rentalId")Long rentalId);


}
