package com.example.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.sms.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}