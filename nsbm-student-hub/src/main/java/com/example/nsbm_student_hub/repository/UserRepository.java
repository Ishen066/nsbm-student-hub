package com.example.nsbm_student_hub.repository;

import com.example.nsbm_student_hub.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
