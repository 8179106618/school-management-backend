package com.example.sms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sms.entity.Admin;
import com.example.sms.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminRestController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {

        Admin loggedInAdmin = adminService.login(admin.getUsername(), admin.getPassword());

        if (loggedInAdmin != null) {
            return "Login Successful";
        } else {
            return "Invalid Username or Password";
        }
    }
    
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email,
                                 @RequestParam String newPassword) {

        return adminService.forgotPassword(email, newPassword);
    }
    
    
}
