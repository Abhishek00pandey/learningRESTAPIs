package com.abhishek.pandey.learningRESTAPIs.controller;


import com.abhishek.pandey.learningRESTAPIs.DTO.StudentDTO;
import com.abhishek.pandey.learningRESTAPIs.DTO.addStudentRequestDto;
import com.abhishek.pandey.learningRESTAPIs.service.studentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Students")
public class StudentControlller {
    private final studentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentsByid(@PathVariable long id) {
        return ResponseEntity.ok(studentService.getStudentsByid(id));
    }

    @PostMapping
    public ResponseEntity<StudentDTO> CreateNewStudent(@RequestBody @Valid addStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudents(@PathVariable long id) {
        studentService.deleteStudentsById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudents(@PathVariable Long id,
                                                     @RequestBody addStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudentsPartial(@PathVariable Long id,
                                                            @RequestBody Map<String, Object> updates){
        return ResponseEntity.ok(studentService.updateStudentPartial(id,updates));
    }
}
