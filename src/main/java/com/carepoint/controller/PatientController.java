package com.carepoint.controller;

import com.carepoint.entity.Appointment;
import com.carepoint.repository.AppointmentRepository;
import com.carepoint.repository.DoctorRepository;
import com.carepoint.service.AppointmentService;
import com.carepoint.service.PhoneNumberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Controller
@RequestMapping("/patient")
public class PatientController {
    private final AppointmentService service;
    private final AppointmentRepository appointments;
    private final DoctorRepository doctors;
    private final PhoneNumberService phones;

    public PatientController(AppointmentService service, AppointmentRepository appointments, DoctorRepository doctors, PhoneNumberService phones) {
        this.service=service; this.appointments=appointments; this.doctors=doctors; this.phones=phones;
    }

    @GetMapping public String patient(Model model) {
        model.addAttribute("doctors", doctors.findAll());
        return "patient";
    }

    @PostMapping("/book")
    public String book(@RequestParam String fullName, @RequestParam String phone, @RequestParam(required=false) String email,
        @RequestParam(required=false) Integer age, @RequestParam(required=false) String gender, @RequestParam Long doctorId,
        @RequestParam LocalDate appointmentDate, @RequestParam LocalTime appointmentTime, RedirectAttributes redirect) {
        try {
            Appointment saved=service.book(fullName,phone,email,age,gender,doctorId,appointmentDate,appointmentTime);
            return "redirect:/patient/appointment/"+saved.getId();
        } catch (Exception ex) {
            String message=ex.getMessage();
            redirect.addFlashAttribute("error", message == null || message.contains("constraint") ? "Sorry, this slot was just booked. Please choose another time." : message);
            return "redirect:/patient";
        }
    }

    // This endpoint is called by the booking page; availability is always checked from the database.
    @GetMapping("/availability")
    @ResponseBody
    public ResponseEntity<Map<String,Object>> availability(@RequestParam Long doctorId, @RequestParam LocalDate date) {
        Map<String,Object> result=new HashMap<>();
        if (date.isBefore(LocalDate.now())) {
            result.put("available", false); result.put("message", "Please select today or a future date."); result.put("slots", List.of());
            return ResponseEntity.ok(result);
        }
        var doctor=doctors.findById(doctorId);
        if (doctor.isEmpty() || !doctor.get().isAvailable()) {
            result.put("available", false); result.put("message", "This doctor is currently unavailable."); result.put("slots", List.of());
            return ResponseEntity.ok(result);
        }
        List<String> slots=service.availableSlots(doctorId,date).stream().map(LocalTime::toString).toList();
        result.put("available", true); result.put("message", slots.isEmpty() ? "No slots are available for this date." : "Available slots loaded."); result.put("slots", slots);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/appointment/{id}")
    public String receipt(@PathVariable Long id, Model model) {
        model.addAttribute("appointment", appointments.findById(id).orElseThrow(()->new IllegalArgumentException("Appointment not found.")));
        return "appointment-receipt";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) { return "patient-dashboard"; }

    @PostMapping("/dashboard")
    public String findAppointments(@RequestParam String phone, Model model) {
        try {
            String normalized=phones.normalizeIndianMobile(phone);
            model.addAttribute("patientPhone", normalized);
            model.addAttribute("appointments", appointments.findByPatientPhoneOrderByAppointmentDateDescAppointmentTimeDesc(normalized));
        } catch (IllegalArgumentException ex) {
            model.addAttribute("lookupError", ex.getMessage());
        }
        model.addAttribute("enteredPhone", phone);
        return "patient-dashboard";
    }
}
