
package com.ignite.repository;

import com.ignite.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private static final List<Student> students = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong();

    static {
        students.add(new Student(counter.incrementAndGet(), "John Doe", "john.doe@example.com", "Computer Science"));
        students.add(new Student(counter.incrementAndGet(), "Jane Smith", "jane.smith@example.com", "Mathematics"));
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Optional<Student> findById(long id) {
        return students.stream().filter(student -> student.getId() == id).findFirst();
    }

    @Override
    public Optional<Student> findByEmail(String email) {
        return students.stream().filter(student -> student.getEmail().equalsIgnoreCase(email)).findFirst();
    }

    @Override
    public Student save(Student student) {
        if (student.getId() == 0) {
            student.setId(counter.incrementAndGet());
            students.add(student);
        } else {
            findById(student.getId()).ifPresent(s -> {
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setCourse(student.getCourse());
            });
        }
        return student;
    }

    @Override
    public void deleteById(long id) {
        findById(id).ifPresent(students::remove);
    }
}
