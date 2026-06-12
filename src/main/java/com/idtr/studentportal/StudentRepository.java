package com.idtr.studentportal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContaining(String name);

    Student findByEmailAndPassword(
            String email,
            String password);

}