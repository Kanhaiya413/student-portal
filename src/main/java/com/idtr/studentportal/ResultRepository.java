package com.idtr.studentportal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultRepository
        extends JpaRepository<Result, Long> {

    List<Result> findByStudentId(Long studentId);

    List<Result> findByStudentIdAndSemester(
            Long studentId,
            String semester);

}