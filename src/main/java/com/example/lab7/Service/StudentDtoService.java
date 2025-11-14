package com.example.lab7.Service;

import com.example.lab7.dto.StudentDto;
import com.example.lab7.model.Student;
import com.example.lab7.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentDtoService {

    private final StudentRepository repository;

    public List<StudentDto> getStudents() {
        List<Student> students = repository.findAll();
        List<StudentDto> dtos = new ArrayList<>();
        for (Student s : students) {
            dtos.add(toDto(s));
        }
        return dtos;
    }

    public StudentDto getStudent(Long id) {
        Student student = repository.findById(id).orElse(null);
        if (student == null) return null;
        return toDto(student);
    }

    public StudentDto addStudent(StudentDto dto) {
        Student entity = toEntity(dto);
        Student saved = repository.save(entity);
        return toDto(saved);
    }

    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student entity = repository.findById(id).orElse(null);
        if (entity == null) return null;
        entity.setName(dto.getName());
        entity.setAge(dto.getAge());
        Student updated = repository.save(entity);
        return toDto(updated);
    }

    public boolean deleteStudent(Long id) {
        Student entity = repository.findById(id).orElse(null);
        if (entity == null) return false;
        repository.delete(entity);
        return true;
    }

    private StudentDto toDto(Student student) {
        return StudentDto.builder()
                .name(student.getName())
                .age(student.getAge())
                .build();
    }

    private Student toEntity(StudentDto dto) {
        Student s = new Student();
        s.setName(dto.getName());
        s.setAge(dto.getAge());
        return s;
    }
}
