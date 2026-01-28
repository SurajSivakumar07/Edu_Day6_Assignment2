package com.example.service;

import com.example.dto.StudentDTO;
import com.example.dto.TeacherDTO;
import com.example.entity.Student;
import com.example.entity.Teacher;
import com.example.mapper.StudentMapper;
import com.example.mapper.TeacherMapper;
import com.example.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private StudentMapper studentMapper;

    public List<StudentDTO> getStudentsByDepartment(String department) {
        List<Student> students = teacherRepository.findStudentsByDepartment(department);
        return studentMapper.toDTOList(students);
    }

    public Double getAverageMarkByDepartment(String department) {
        Optional<Double> averageMark = teacherRepository.findAverageMarkByDepartment(department);
        return averageMark.orElse(null);
    }

    public TeacherDTO createTeacherWithStudents(TeacherDTO teacherDTO) {
        Teacher teacher = teacherMapper.toEntity(teacherDTO);
        if (teacher.getStudents() != null) {
            for (Student student : teacher.getStudents()) {
                student.setTeacher(teacher);
            }
        }
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDTO(savedTeacher);
    }

    public List<TeacherDTO> getAllTeachers() {
        List<Teacher> teachers = teacherRepository.findAll();
        return teacherMapper.toDTOList(teachers);
    }

    public Optional<TeacherDTO> getTeacherById(Integer id) {
        return teacherRepository.findById(id)
                .map(teacherMapper::toDTO);
    }
}
