package com.LandSale.Land_Sale.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.LandSale.Land_Sale.entity.Appointment;
import com.LandSale.Land_Sale.repository.AppointmentRepository;

import java.util.List;

/**
 * Service layer for managing Appointment operations.
 * Handles business logic for CRUD operations on appointments.
 */
@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    // Create appointment
    public Appointment createAppointment(Appointment appointment) {
        appointment.setStatus("PENDING");
        return repository.save(appointment);
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // Get appointments by buyer
    public List<Appointment> getByBuyer(Long buyerId) {
        return repository.findByBuyerId(buyerId);
    }

    // Get appointments by land
    public List<Appointment> getByLand(Long landId) {
        return repository.findByLandId(landId);
    }

    // Get pending appointments
    public List<Appointment> getPendingAppointments() {
        return repository.findByStatus("PENDING");
    }

    // Approve appointment
    public Appointment approveAppointment(Long id, String adminNotes) {
        Appointment apt = repository.findById(id).orElse(null);
        if (apt != null) {
            apt.setStatus("APPROVED");
            apt.setAdminNotes(adminNotes);
            return repository.save(apt);
        }
        return null;
    }

    // Reject appointment
    public Appointment rejectAppointment(Long id, String adminNotes) {
        Appointment apt = repository.findById(id).orElse(null);
        if (apt != null) {
            apt.setStatus("REJECTED");
            apt.setAdminNotes(adminNotes);
            return repository.save(apt);
        }
        return null;
    }

    // Cancel appointment
    public Appointment cancelAppointment(Long id) {
        Appointment apt = repository.findById(id).orElse(null);
        if (apt != null) {
            apt.setStatus("CANCELLED");
            return repository.save(apt);
        }
        return null;
    }

    // Delete appointment
    public void deleteAppointment(Long id) {
        repository.deleteById(id);
    }

    // Get appointment by ID
    public Appointment getAppointmentById(Long id) {
        return repository.findById(id).orElse(null);
    }
}
