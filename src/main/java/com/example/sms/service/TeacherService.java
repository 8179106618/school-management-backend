package com.example.sms.service;

import java.util.List;
import com.example.sms.entity.Teacher;

public interface TeacherService {

    List<Teacher> getAllTeachers();

    Teacher saveTeacher(Teacher teacher);

    Teacher getTeacherById(Long id);

    Teacher updateTeacher(Long id, Teacher teacher);

    void deleteTeacher(Long id);
}
