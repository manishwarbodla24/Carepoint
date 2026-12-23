package com.carepoint.entity;

import jakarta.persistence.*;

@Entity
public class Patient {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String fullName;
    @Column(nullable=false) private String phone;
    private String email;
    private Integer age;
    private String gender;
    public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public Integer getAge(){return age;} public void setAge(Integer v){age=v;}
    public String getGender(){return gender;} public void setGender(String v){gender=v;}
}
