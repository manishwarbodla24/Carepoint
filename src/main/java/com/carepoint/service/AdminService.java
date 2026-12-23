package com.carepoint.service;

import com.carepoint.entity.*;
import com.carepoint.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {
    private final PatientRepository patients; private final DoctorRepository doctors;
    private final AppointmentRepository appointments; private final MedicalRecordRepository records;
    public AdminService(PatientRepository p, DoctorRepository d, AppointmentRepository a, MedicalRecordRepository r){
        patients=p;doctors=d;appointments=a;records=r;
    }
    public List<Patient> patients(){return patients.findAll();}
    public List<Doctor> doctors(){return doctors.findAll();}
    public List<Appointment> appointments(){return appointments.findAll();}
    public List<MedicalRecord> records(){return records.findAll();}
}
