package com.rt.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rt.entity.Student;

public interface Registerdao extends JpaRepository<Student, Integer> {

}