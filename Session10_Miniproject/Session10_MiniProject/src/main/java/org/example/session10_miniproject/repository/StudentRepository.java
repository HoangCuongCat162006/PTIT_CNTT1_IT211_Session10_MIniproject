package org.example.session10_miniproject.repository;

import org.example.session10_miniproject.entity.Student;
import org.example.session10_miniproject.repository.StudentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
