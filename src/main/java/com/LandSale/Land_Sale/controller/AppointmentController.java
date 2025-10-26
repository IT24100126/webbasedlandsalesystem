package com.LandSale.Land_Sale.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.LandSale.Land_Sale.entity.Appointment;
import com.LandSale.Land_Sale.service.AppointmentService;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for managing Appointment operations.
 * All endpoints are prefixed with /api/appointments.
 */
@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    // Create appointment
    @PostMapping
    public ResponseEntity<Appointment> create(@RequestBody Appointment appointment) {
        Appointment created = service.createAppointment(appointment);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Get all appointments
    @GetMapping
    public ResponseEntity<List<Appointment>> getAll() {
        List<Appointment> appointments = service.getAllAppointments();
        return ResponseEntity.ok(appointments);
    }

    // Get buyer appointments
    @GetMapping("/buyer/{buyerId}")
    public ResponseEntity<List<Appointment>> getByBuyer(@PathVariable Long buyerId) {
        List<Appointment> appointments = service.getByBuyer(buyerId);
        return ResponseEntity.ok(appointments);
    }

    // Get land appointments
    @GetMapping("/land/{landId}")
    public ResponseEntity<List<Appointment>> getByLand(@PathVariable Long landId) {
        List<Appointment> appointments = service.getByLand(landId);
        return ResponseEntity.ok(appointments);
    }

    // Get pending appointments
    @GetMapping("/pending")
    public ResponseEntity<List<Appointment>> getPending() {
        List<Appointment> appointments = service.getPendingAppointments();
        return ResponseEntity.ok(appointments);
    }

    // Get appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable Long id) {
        Appointment appointment = service.getAppointmentById(id);
        if (appointment != null) {
            return ResponseEntity.ok(appointment);
        }
        return ResponseEntity.notFound().build();
    }

    // Approve appointment
    @PutMapping("/{id}/approve")
    public ResponseEntity<Appointment> approve(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String notes = body.getOrDefault("adminNotes", "");
        Appointment appointment = service.approveAppointment(id, notes);
        if (appointment != null) {
            return ResponseEntity.ok(appointment);
        }
        return ResponseEntity.notFound().build();
    }

    // Reject appointment
    @PutMapping("/{id}/reject")
    public ResponseEntity<Appointment> reject(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String notes = body.getOrDefault("adminNotes", "");
        Appointment appointment = service.rejectAppointment(id, notes);
        if (appointment != null) {
            return ResponseEntity.ok(appointment);
        }
        return ResponseEntity.notFound().build();
    }

    // Cancel appointment
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Appointment> cancel(@PathVariable Long id) {
        Appointment appointment = service.cancelAppointment(id);
        if (appointment != null) {
            return ResponseEntity.ok(appointment);
        }
        return ResponseEntity.notFound().build();
    }

    // Delete appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteAppointment(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
