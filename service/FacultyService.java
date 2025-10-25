package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school.model.Faculty;

import java.util.*;

@Service
public class FacultyService {

    private final Map<Long, Faculty> faculties = new HashMap<>();
    private Long generatedFacultyId = 0L;

    public Faculty createFaculty (Faculty faculty) {
        faculty.setFacultyId(generatedFacultyId++);
        faculties.put(faculty.getFacultyId(), faculty);
        generatedFacultyId++;
        return faculty;
    }

    public Faculty getFacultyById (Long facultyId) {
        return faculties.get(facultyId);
    }

    public Faculty updateFaculty (Faculty faculty) {
        if (!faculties.containsKey(faculty.getFacultyId())) {
            return null;
        }
        faculties.put(faculty.getFacultyId(), faculty);
        return faculty;
    }

    public Faculty deleteFacultity (Long facultyId) {
        return faculties.remove(facultyId);
    }

    public Collection<Faculty> findByColor(String color) {
        ArrayList<Faculty> result = new ArrayList<>();
        for (Faculty faculty : faculties.values()) {
            if (Objects.equals(faculty.getColor(), color)) {
                result.add(faculty);
            }
        }
        return result;
    }

}
