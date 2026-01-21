package com.abhishek.pandey.learningRESTAPIs.service;

import com.abhishek.pandey.learningRESTAPIs.DTO.StudentDTO;
import com.abhishek.pandey.learningRESTAPIs.DTO.addStudentRequestDto;
import com.abhishek.pandey.learningRESTAPIs.entity.studentEntity;

import java.util.List;
import java.util.Map;

public interface studentService {
    List<StudentDTO> getAllStudents();

    StudentDTO getStudentsByid(long id);

    StudentDTO createNewStudent(addStudentRequestDto addStudentRequestDto);

    void deleteStudentsById(long id);

    StudentDTO updateStudent(long id, addStudentRequestDto addStudentRequestDto);

    StudentDTO updateStudentPartial(Long id, Map<String, Object> updates);
}
