
package com.ignite.service;

import com.ignite.exception.DuplicateEmailException;
import com.ignite.exception.StudentNotFoundException;
import com.ignite.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentServiceImplTest {

    @Autowired
    private StudentService studentService;

    @Test
    void getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        assertFalse(students.isEmpty());
    }

    @Test
    void getStudentById() {
        Student student = studentService.getStudentById(1L);
        assertNotNull(student);
    }

    @Test
    void getStudentById_notFound() {
        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(100L));
    }

    @Test
    void createStudent() {
        Student student = new Student(0, "New Student", "new.student@example.com", "New Course");
        Student createdStudent = studentService.createStudent(student);
        assertNotNull(createdStudent);
    }

    @Test
    void createStudent_duplicateEmail() {
        Student student = new Student(0, "Duplicate Student", "john.doe@example.com", "Duplicate Course");
        assertThrows(DuplicateEmailException.class, () -> studentService.createStudent(student));
    }

    @Test
    void updateStudent() {
        Student student = new Student(0, "Updated Name", "john.doe@example.com", "Updated Course");
        Student updatedStudent = studentService.updateStudent(1L, student);
        assertEquals("Updated Name", updatedStudent.getName());
    }

    @Test
    void deleteStudent() {
        studentService.deleteStudent(1L);
        assertThrows(StudentNotFoundException.class, () -> studentService.getStudentById(1L));
    }
}
