package com.example.hogwarts.controller;

import com.example.hogwarts.domain.Student;
import com.example.hogwarts.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("{id}")
    public Student find(@PathVariable long id) {
        return studentService.find(id);
    }

    @GetMapping
    public Collection<Student> findByAge(@RequestParam(required = false) Integer age) {
        if (age != null) {
            return studentService.findByAge(age);
        }
        return studentService.findAll();
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        return studentService.create(student);
    }

    @PutMapping
    public Student edit(@RequestBody Student student) {
        return studentService.edit(student);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id) {
        studentService.delete(id);
    }
}