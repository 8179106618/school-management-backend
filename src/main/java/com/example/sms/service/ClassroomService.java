package com.example.sms.service;

import java.util.List;

import com.example.sms.entity.Classroom;

public interface ClassroomService {

    List<Classroom> getAllClasses();

    Classroom saveClass(Classroom classroom);

    Classroom getClassById(Long id);

    Classroom updateClass(Classroom classroom);

    void deleteClassById(Long id);

}
