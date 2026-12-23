package com.carepoint.config;

import com.carepoint.entity.Admin;
import com.carepoint.entity.Doctor;
import com.carepoint.repository.AdminRepository;
import com.carepoint.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(AdminRepository admins, DoctorRepository doctors, PasswordEncoder encoder) {
        return args -> {
            if (admins.findByUsername("admin").isEmpty()) {
                Admin a=new Admin();a.setUsername("admin");a.setPassword(encoder.encode("ChangeMe@2026"));admins.save(a);
            }
            if (doctors.count()==0) {
                add(doctors,"Dr. Ananya Rao","Cardiology","ananya@carepoint.test");
                add(doctors,"Dr. Rahul Sharma","General Medicine","rahul@carepoint.test");
                add(doctors,"Dr. Meera Iyer","Dermatology","meera@carepoint.test");
            }
        };
    }
    private void add(DoctorRepository repo,String name,String specialization,String email){
        Doctor d=new Doctor();d.setName(name);d.setSpecialization(specialization);d.setEmail(email);d.setAvailable(true);repo.save(d);
    }
}
