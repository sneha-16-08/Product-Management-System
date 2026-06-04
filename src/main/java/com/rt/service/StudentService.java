package com.rt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.dao.Registerdao;
import com.rt.entity.Student;

@Service
public class StudentService {

    @Autowired
    private Registerdao registerdao;

    
    public Student register(Student student) {

        return registerdao.save(student);
    }


    public List<Student> getAllStudents() {

        return registerdao.findAll();
    }

  
    public Student updateStudent(int id, Student student) {

        Optional<Student> optional = registerdao.findById(id);

        if (optional.isPresent()) {

            Student oldStudent = optional.get();

            oldStudent.setName(student.getName());
            oldStudent.setEmail(student.getEmail());

            return registerdao.save(oldStudent);
        }

        return null;
    }

    
    public String deleteStudent(int id) {

        registerdao.deleteById(id);

        return "Student Deleted Successfully";
    }
}