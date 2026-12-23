package com.carepoint.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames={"doctor_id","appointmentDate","appointmentTime"}))
public class Appointment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Doctor doctor;
    @ManyToOne(optional=false) private Patient patient;
    @Column(nullable=false) private LocalDate appointmentDate;
    @Column(nullable=false) private LocalTime appointmentTime;
    private String status = "BOOKED";
    public Long getId(){return id;} public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
    public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
    public LocalDate getAppointmentDate(){return appointmentDate;} public void setAppointmentDate(LocalDate v){appointmentDate=v;}
    public LocalTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalTime v){appointmentTime=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
