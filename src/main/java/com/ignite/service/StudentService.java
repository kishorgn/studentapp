
package com.ignite.service;

import com.ignite.model.Student;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(long id);

    Student createStudent(Student student);

    Student updateStudent(long id, Student student);

    void deleteStudent(long id);
}
