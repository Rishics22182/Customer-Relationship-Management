package com.app.crm.dto;
import com.app.crm.enums.EmployeeStatus;
import lombok.*;
import java.time.LocalDate;

@Data
public class EmployeeCreateDTO {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private LocalDate joiningDate;
    private double salary;
    private String username;
    private String password;
    private Long departmentId;
    private Long managerId;
}
