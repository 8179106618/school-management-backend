package com.example.sms.service;

import java.util.List;
import com.example.sms.entity.Attendance;

public interface AttendanceService {

    List<Attendance> getAllAttendance();

    Attendance saveAttendance(Attendance attendance);

    Attendance getAttendanceById(Long id);

    Attendance updateAttendance(Attendance attendance);

    void deleteAttendanceById(Long id);
}