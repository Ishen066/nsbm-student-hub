package com.example.nsbm_student_hub.repository;

import com.example.nsbm_student_hub.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
