
package com.harsha.student_management_web.service;

import com.harsha.student_management_web.Student;
import com.harsha.student_management_web.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDateTime;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudentById(int id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    public long getTotalStudents() {
        return repository.count();
    }

    public long getNewStudentsLast7Days() {
        return repository.countByCreatedAtAfter(
                LocalDateTime.now().minusDays(7));
    }

    public List<Student> searchStudents(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}
