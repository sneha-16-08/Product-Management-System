package com.rt.cntrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rt.entity.Student;
import com.rt.service.StudentService;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    StudentService service;

    
    @PostMapping("/register")
    public Student register(@RequestBody Student student) {

        return service.register(student);
    }

   
    @GetMapping("/all")
    public List<Student> getAllStudents() {

        return service.getAllStudents();
    }
    
    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student student) {

        return service.updateStudent(id, student);
    }

    
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {

        return service.deleteStudent(id);
    }
}