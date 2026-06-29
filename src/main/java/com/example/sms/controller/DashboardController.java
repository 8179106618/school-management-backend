package com.example.sms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sms.dto.DashboardDto;
import com.example.sms.repository.AttendanceRepository;
import com.example.sms.repository.ClassroomRepository;
import com.example.sms.repository.StudentRepository;
import com.example.sms.repository.TeacherRepository;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @GetMapping
    public DashboardDto getDashboardData() {

        DashboardDto dashboard = new DashboardDto();

        dashboard.setTotalStudents(studentRepository.count());
        dashboard.setTotalTeachers(teacherRepository.count());
        dashboard.setTotalClasses(classroomRepository.count());
        dashboard.setTotalAttendance(attendanceRepository.count());

        return dashboard;
    }
}
