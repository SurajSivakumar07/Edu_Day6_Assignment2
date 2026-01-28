package com.example.mapper;

import com.example.dto.StudentDTO;
import com.example.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDTO toDTO(Student student);

    @Mapping(target = "teacher", ignore = true)
    Student toEntity(StudentDTO studentDTO);

    List<StudentDTO> toDTOList(List<Student> students);

    Set<StudentDTO> toDTOSet(Set<Student> students);

    List<Student> toEntityList(List<StudentDTO> studentDTOs);

    Set<Student> toEntitySet(Set<StudentDTO> studentDTOs);
}
