package com.carepoint.controller;
import com.carepoint.repository.DoctorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
    private final DoctorRepository doctors;
    public HomeController(DoctorRepository doctors){this.doctors=doctors;}
    @GetMapping("/") public String home(Model model){model.addAttribute("doctors",doctors.findAll());return "index";}
    @GetMapping("/admin/login") public String login(){return "admin-login";}
}
