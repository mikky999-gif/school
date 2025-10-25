package ru.hogwarts.school.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.service.FacultyService;

import java.util.Collection;
import java.util.Collections;

@RestController
@RequestMapping("/faculty")

public class FacultyController {
private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @GetMapping("{facultyId}")
    public ResponseEntity<Faculty> getFacultyById(@PathVariable Long facultyId) {
        Faculty faculty = facultyService.getFacultyById(facultyId);
        if (faculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculty);

    }

    /*public Faculty getFacultyById(@PathVariable Long facultyId) {
        return facultyService.getFacultyById(facultyId);
    }*/


    @PostMapping
    public Faculty createFaculty(@RequestBody Faculty faculty) {
        return facultyService.createFaculty(faculty);
    }

    @PutMapping
    public ResponseEntity<Faculty> updateFaculty(@RequestBody Faculty faculty) {
        Faculty foundFaculty = facultyService.updateFaculty(faculty);
            if (foundFaculty == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            return ResponseEntity.ok(foundFaculty);
        }

    /*@PutMapping("{facultyId}")
    public Faculty updateFaculty(@PathVariable("facultyId") Long facultyId, @RequestBody Faculty faculty) {
            return facultyService.updateFaculty(faculty);
        }*/

    @DeleteMapping("{facultyId}")
    public ResponseEntity<Void> deleteFacultity(@PathVariable Long facultyId) {
        facultyService.deleteFacultity(facultyId);
        return ResponseEntity.ok().build();
    }

/*
    @DeleteMapping("{facultyId}")
    public Faculty deleteFacultity(@PathVariable Long facultyId) {
        return facultyService.deleteFacultity(facultyId);
    }
*/

    @GetMapping
    public ResponseEntity<Collection<Faculty>> findFaculties(@RequestParam(required = false) String color) {
        if (color != null && !color.isBlank()) {
            return ResponseEntity.ok(facultyService.findByColor(color));
        }
        return ResponseEntity.ok(Collections.emptyList());
    }

}
