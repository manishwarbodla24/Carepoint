package com.carepoint.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class MedicalRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private Patient patient;
    @ManyToOne private Doctor doctor;
    private LocalDate recordDate = LocalDate.now();
    @Column(length=4000) private String diagnosis;
    @Column(length=4000) private String treatment;
    public Long getId(){return id;} public Patient getPatient(){return patient;} public void setPatient(Patient v){patient=v;}
    public Doctor getDoctor(){return doctor;} public void setDoctor(Doctor v){doctor=v;}
    public LocalDate getRecordDate(){return recordDate;} public void setRecordDate(LocalDate v){recordDate=v;}
    public String getDiagnosis(){return diagnosis;} public void setDiagnosis(String v){diagnosis=v;}
    public String getTreatment(){return treatment;} public void setTreatment(String v){treatment=v;}
}
