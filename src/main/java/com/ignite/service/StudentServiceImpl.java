
package com.ignite.service;

import com.ignite.exception.DuplicateEmailException;
import com.ignite.exception.StudentNotFoundException;
import com.ignite.model.Student;
import com.ignite.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(long id) {
        return studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    @Override
    public Student createStudent(Student student) {
        studentRepository.findByEmail(student.getEmail()).ifPresent(s -> {
            throw new DuplicateEmailException("Email already exists: " + student.getEmail());
        });
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(long id, Student student) {
        Student existingStudent = getStudentById(id);
        studentRepository.findByEmail(student.getEmail()).ifPresent(s -> {
            if (s.getId() != id) {
                throw new DuplicateEmailException("Email already exists: " + student.getEmail());
            }
        });
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(long id) {
        getStudentById(id);
        studentRepository.deleteById(id);
    }
}
