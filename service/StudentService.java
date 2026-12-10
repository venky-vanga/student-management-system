package com.example.studentmanagement.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.dto.StudentDTO;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public void saveStudent(StudentDTO dto) {

        Student student ;

        if(dto.getId() != null) {

            student = repository.findById(dto.getId())
                    .orElse(new Student());

        }
        else {

            student = new Student();
        }

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setPhoneNumber(dto.getPhoneNumber());

        repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
    public StudentDTO getStudentById(Long id) {

        Student student =
                repository.findById(id).orElse(null);

        StudentDTO dto = new StudentDTO();

        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        dto.setPhoneNumber(student.getPhoneNumber());

        return dto;
    }
}