
package com.ignite.controller;

import com.ignite.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class StudentControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getAllStudents() {
        ResponseEntity<Student[]> response = restTemplate.getForEntity("http://localhost:" + port + "/api/students", Student[].class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void getStudentById() {
        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:" + port + "/api/students/1", Student.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void createStudent() {
        Student student = new Student(0, "Test Student", "test@example.com", "Test Course");
        ResponseEntity<Student> response = restTemplate.postForEntity("http://localhost:" + port + "/api/students", student, Student.class);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
    }

    @Test
    void updateStudent() {
        Student student = new Student(0, "Updated Student", "john.doe@example.com", "Updated Course");
        restTemplate.put("http://localhost:" + port + "/api/students/1", student);
        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:" + port + "/api/students/1", Student.class);
        assertEquals("Updated Student", response.getBody().getName());
    }

    @Test
    void deleteStudent() {
        restTemplate.delete("http://localhost:" + port + "/api/students/1");
        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:" + port + "/api/students/1", Student.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
