
package com.ignite.repository;

import com.ignite.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentRepositoryImplTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void findAll() {
        List<Student> students = studentRepository.findAll();
        assertFalse(students.isEmpty());
    }

    @Test
    void findById() {
        Optional<Student> student = studentRepository.findById(1L);
        assertTrue(student.isPresent());
    }

    @Test
    void findByEmail() {
        Optional<Student> student = studentRepository.findByEmail("john.doe@example.com");
        assertTrue(student.isPresent());
    }

    @Test
    void save() {
        Student student = new Student(0, "Test Student", "test.student@example.com", "Test Course");
        Student savedStudent = studentRepository.save(student);
        assertNotNull(savedStudent);
        assertEquals("Test Student", savedStudent.getName());
    }

    @Test
    void deleteById() {
        studentRepository.deleteById(2L);
        Optional<Student> student = studentRepository.findById(2L);
        assertFalse(student.isPresent());
    }
}
