
package com.harsha.student_management_web.repository;

import com.harsha.student_management_web.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.time.LocalDateTime;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByNameContainingIgnoreCase(String name);

    long countByCreatedAtAfter(LocalDateTime date);
}
