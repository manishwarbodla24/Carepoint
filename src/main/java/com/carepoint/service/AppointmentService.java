package com.carepoint.service;

import com.carepoint.entity.*;
import com.carepoint.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {
    private static final List<LocalTime> DAILY_SLOTS=List.of(LocalTime.of(9,0),LocalTime.of(10,0),LocalTime.of(11,0),LocalTime.NOON,LocalTime.of(14,0),LocalTime.of(15,0),LocalTime.of(16,0));
    private final AppointmentRepository appointments;
    private final DoctorRepository doctors;
    private final PatientRepository patients;
    private final PhoneNumberService phones;
    public AppointmentService(AppointmentRepository a, DoctorRepository d, PatientRepository p, PhoneNumberService phones){appointments=a;doctors=d;patients=p;this.phones=phones;}

    public List<LocalTime> availableSlots(Long doctorId, LocalDate date) {
        return DAILY_SLOTS.stream().filter(time -> !appointments.existsByDoctorIdAndAppointmentDateAndAppointmentTime(doctorId,date,time)).toList();
    }

    @Transactional
    public Appointment book(String patientName, String phone, String email, Integer age, String gender,
                            Long doctorId, LocalDate date, LocalTime time) {
        if (date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Please choose today or a future date.");
        Doctor doctor=doctors.findById(doctorId).orElseThrow(()->new IllegalArgumentException("Doctor not found."));
        if (!doctor.isAvailable()) throw new IllegalArgumentException("Not available: this doctor is currently unavailable.");
        if (!DAILY_SLOTS.contains(time)) throw new IllegalArgumentException("Please select a valid appointment time.");
        if (appointments.existsByDoctorIdAndAppointmentDateAndAppointmentTime(doctorId,date,time))
            throw new IllegalArgumentException("Not available: this time slot is already booked. Please choose another time.");
        Patient p=new Patient(); p.setFullName(patientName);p.setPhone(phones.normalizeIndianMobile(phone));p.setEmail(email);p.setAge(age);p.setGender(gender);
        patients.save(p);
        Appointment a=new Appointment();a.setPatient(p);a.setDoctor(doctor);a.setAppointmentDate(date);a.setAppointmentTime(time);
        return appointments.save(a);
    }
    public List<Appointment> all(){return appointments.findAll();}
}
