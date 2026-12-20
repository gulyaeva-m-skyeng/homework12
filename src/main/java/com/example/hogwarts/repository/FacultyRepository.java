package com.example.hogwarts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hogwarts.domain.Faculty;

import java.util.Collection;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

    Collection<Faculty> findByColor(String color);
}