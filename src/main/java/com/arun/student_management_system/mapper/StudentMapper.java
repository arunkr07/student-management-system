package com.arun.student_management_system.mapper;

import com.arun.student_management_system.dto.StudentDTO;
import com.arun.student_management_system.entity.Student;

public class StudentMapper {

    public static StudentDTO mapToStudentDTO(Student student) {

        return new StudentDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }

    public static Student mapToStudent(StudentDTO studentDTO) {

        return new Student(
                studentDTO.getId(),
                studentDTO.getFirstName(),
                studentDTO.getLastName(),
                studentDTO.getEmail()
        );
    }
}