package ru.hogwarts.school.service;

import ru.hogwarts.school.model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class StudentService {

    private final Map<Long, Student> students = new HashMap<>();
    private Long generatedStudenstId = 0L;

    public Student createStudent (Student student) {
        student.setStudentId(generatedStudenstId++);
        students.put(student.getStudentId(), student);
        return student;
    }

    public Student getStudent (Long studenstId) {
        return students.get(studenstId);
    }

    public Student updateStudent (Student student) {
        if (!students.containsKey(student.getStudentId())) {
            return null;
        }
        students.put(student.getStudentId(), student);
        return student;
    }

    public Student deleteStudent (Long facultyId) {
        return students.remove(facultyId);
    }

    public Collection<Student> findByAge(int age) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getAge() == age) {
                result.add(student);
            }
        }
        return result;
    }

}
