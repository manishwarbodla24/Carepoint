package com.carepoint.controller;
import com.carepoint.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller @RequestMapping("/admin")
public class AdminController {
    private final AdminService service;
    public AdminController(AdminService service){this.service=service;}
    @GetMapping("/dashboard") public String dashboard(Model model){
        model.addAttribute("patients",service.patients());
        model.addAttribute("doctors",service.doctors());
        model.addAttribute("appointments",service.appointments());
        model.addAttribute("records",service.records());
        return "admin-dashboard";
    }
}
