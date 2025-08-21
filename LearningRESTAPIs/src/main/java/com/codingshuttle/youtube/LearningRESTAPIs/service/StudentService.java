package com.codingshuttle.youtube.LearningRESTAPIs.service;

import com.codingshuttle.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;


public interface StudentService {

    //StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);
    StudentDto createNewStudent(@Valid AddStudentRequestDto addStudentRequestDto);

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
