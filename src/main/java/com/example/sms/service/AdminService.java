package com.example.sms.service;

import com.example.sms.entity.Admin;

public interface AdminService {

    Admin login(String username, String password);

    String forgotPassword(String email, String newPassword);
}
