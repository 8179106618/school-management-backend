package com.example.sms.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Admin;
import com.example.sms.repository.AdminRepository;
import com.example.sms.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public Admin login(String username, String password) {

        Optional<Admin> admin = adminRepository.findByUsername(username);

        if (admin.isPresent() && admin.get().getPassword().equals(password)) {
            return admin.get();
        }

        return null;
    }
    @Override
    public String forgotPassword(String email, String newPassword) {

        Admin admin = adminRepository.findByEmail(email);

        if (admin != null) {
            admin.setPassword(newPassword);
            adminRepository.save(admin);
            return "Password Updated Successfully";
        }

        return "Email Not Found";
    }
}
