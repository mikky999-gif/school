package ru.hogwarts.school.model;

import java.util.Objects;

public class Student {
    private Long studentId;
    private String name;
    private int age;

    public Student(Long id, String name, int age) {
        this.studentId = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Student student = (Student) o;
        return studentId == student.studentId && age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, name, age);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + studentId +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public Long getStudentId() {
        return studentId;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
