package com.LandSale.Land_Sale.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.LandSale.Land_Sale.entity.Appointment;

import java.util.List;

/**
 * Repository interface for Appointment entity.
 * Provides CRUD operations and custom queries for appointments.
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    /**
     * Find all appointments by buyer ID
     */
    List<Appointment> findByBuyerId(Long buyerId);

    /**
     * Find all appointments by land ID
     */
    List<Appointment> findByLandId(Long landId);

    /**
     * Find all appointments by status
     */
    List<Appointment> findByStatus(String status);
}
