package com.example.hogwarts.controller;

import com.example.hogwarts.domain.Faculty;
import com.example.hogwarts.service.FacultyService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @GetMapping("{id}")
    public Faculty find(@PathVariable long id) {
        return facultyService.find(id);
    }

    @GetMapping
    public Collection<Faculty> findByColor(@RequestParam(required = false) String color) {
        if (color != null) {
            return facultyService.findByColor(color);
        }
        return facultyService.findAll();
    }

    @PostMapping
    public Faculty create(@RequestBody Faculty faculty) {
        return facultyService.create(faculty);
    }

    @PutMapping
    public Faculty edit(@RequestBody Faculty faculty) {
        return facultyService.edit(faculty);
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable long id) {
        facultyService.delete(id);
    }
}
