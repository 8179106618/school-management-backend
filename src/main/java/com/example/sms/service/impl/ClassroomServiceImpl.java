package com.example.sms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sms.entity.Classroom;
import com.example.sms.repository.ClassroomRepository;
import com.example.sms.service.ClassroomService;

@Service
public class ClassroomServiceImpl implements ClassroomService {

    @Autowired
    private ClassroomRepository classRepository;

    @Override
    public List<Classroom> getAllClasses() {
        return classRepository.findAll();
    }

    @Override
    public Classroom saveClass(Classroom classroom) {
        return classRepository.save(classroom);
    }

    @Override
    public Classroom getClassById(Long id) {
        return classRepository.findById(id).orElse(null);
    }

    @Override
    public Classroom updateClass(Classroom classroom) {
        return classRepository.save(classroom);
    }

    @Override
    public void deleteClassById(Long id) {
        classRepository.deleteById(id);
    }
}
