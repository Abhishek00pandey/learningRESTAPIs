package com.abhishek.pandey.learningRESTAPIs.service.impl;

import com.abhishek.pandey.learningRESTAPIs.DTO.StudentDTO;
import com.abhishek.pandey.learningRESTAPIs.DTO.addStudentRequestDto;
import com.abhishek.pandey.learningRESTAPIs.entity.studentEntity;
import com.abhishek.pandey.learningRESTAPIs.repository.studentsRepository;
import com.abhishek.pandey.learningRESTAPIs.service.studentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements studentService {
    private final studentsRepository studentsRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDTO> getAllStudents() {
        List<studentEntity> students=studentsRepository.findAll();
        return students.stream()
                .map(studentEntity -> modelMapper.map(studentEntity, StudentDTO.class))
                .toList();
    }

    @Override
    public StudentDTO getStudentsByid(long id) {
        studentEntity studentEntity= studentsRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("NO id in DB"+id));
        return modelMapper.map(studentEntity,StudentDTO.class);
    }

    @Override
    public StudentDTO createNewStudent(addStudentRequestDto addStudentRequestDto) {
        studentEntity newStudent=modelMapper.map(addStudentRequestDto,studentEntity.class);
        studentEntity studentEntity=studentsRepository.save(newStudent);
        return modelMapper.map(studentEntity,StudentDTO.class);
    }

    @Override
    public void deleteStudentsById(long id) {
        if(!studentsRepository.existsById(id)){
            throw new IllegalArgumentException("Student Doesn't exist "+id);

        }
        studentsRepository.deleteById(id);
    }

    @Override
    public StudentDTO updateStudent(long id, addStudentRequestDto addStudentRequestDto) {
        studentEntity studentEntity= studentsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO id in DB"+id));
        modelMapper.map(addStudentRequestDto,studentEntity);

        studentEntity students = studentsRepository.save(studentEntity);
        return modelMapper.map(students,StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudentPartial(Long id, Map<String, Object> updates) {
        studentEntity studentEntity= studentsRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO id in DB"+id));
        updates.forEach((field,value)->{
            switch(field){
                case "name":studentEntity.setName((String)value);
                break;
                case "email":studentEntity.setEmail((String)value);
                break;
                default:
                    throw new IllegalArgumentException("Invalid field ");
            }
        });
        studentEntity savedstudents = studentsRepository.save(studentEntity);
        return modelMapper.map(savedstudents,StudentDTO.class);
    }
}
