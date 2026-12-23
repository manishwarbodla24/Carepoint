package com.carepoint.repository;
import com.carepoint.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTime(Long doctorId, LocalDate date, LocalTime time);
    List<Appointment> findByPatientPhoneOrderByAppointmentDateDescAppointmentTimeDesc(String phone);
}
