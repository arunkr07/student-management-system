package com.arun.student_management_system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class StudentDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
}
