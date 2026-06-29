package com.example.sms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.sms.entity.Classroom;
import com.example.sms.service.ClassroomService;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "*")
public class ClassroomRestController {

    @Autowired
    private ClassroomService classroomService;

    @GetMapping
    public List<Classroom> getAllClasses() {
        return classroomService.getAllClasses();
    }

    @PostMapping
    public Classroom saveClass(@RequestBody Classroom classroom) {
        return classroomService.saveClass(classroom);
    }

    @GetMapping("/{id}")
    public Classroom getClassById(@PathVariable Long id) {
        return classroomService.getClassById(id);
    }

    @PutMapping("/{id}")
    public Classroom updateClass(@PathVariable Long id, @RequestBody Classroom classroom) {
        classroom.setId(id);
        return classroomService.updateClass(classroom);
    }

    @DeleteMapping("/{id}")
    public String deleteClass(@PathVariable Long id) {
        classroomService.deleteClassById(id);
        return "Class Deleted Successfully";
    }
}
