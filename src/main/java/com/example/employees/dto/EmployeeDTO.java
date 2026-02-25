package com.example.employees.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    private String fullName;
    private String phoneNumber;
    private String position;
    private LocalDate createdDate;
}