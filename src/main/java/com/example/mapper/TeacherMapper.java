package com.example.mapper;

import com.example.dto.TeacherDTO;
import com.example.entity.Teacher;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = StudentMapper.class)
public interface TeacherMapper {

    TeacherDTO toDTO(Teacher teacher);

    Teacher toEntity(TeacherDTO teacherDTO);

    List<TeacherDTO> toDTOList(List<Teacher> teachers);

    List<Teacher> toEntityList(List<TeacherDTO> teacherDTOs);
}
