package com.example.repository;

import com.example.entity.Student;
import com.example.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    // Find students by department using JPQL
    @Query("SELECT s FROM Student s WHERE s.teacher.department = :dept")
    List<Student> findStudentsByDepartment(@Param("dept") String department);

    // Find average mark of students in a given department using JPQL
    @Query("SELECT AVG(s.mark) FROM Student s WHERE s.teacher.department = :dept")
    Optional<Double> findAverageMarkByDepartment(@Param("dept") String department);

    Optional<Teacher> findByDepartment(String department);
}
