
package com.ignite.repository;

import com.ignite.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    List<Student> findAll();

    Optional<Student> findById(long id);

    Optional<Student> findByEmail(String email);

    Student save(Student student);

    void deleteById(long id);
}
