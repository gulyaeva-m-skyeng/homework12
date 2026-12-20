package com.example.hogwarts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hogwarts.domain.Student;

import java.util.Collection;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Collection<Student> findByAge(int age);
}