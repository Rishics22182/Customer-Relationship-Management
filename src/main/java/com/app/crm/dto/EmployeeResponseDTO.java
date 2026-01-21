package com.app.crm.dto;
import com.app.crm.enums.EmployeeStatus;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EmployeeResponseDTO {
    private Long eid;
    private String name;
    private String email;
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private LocalDate joiningDate;
    private double salary;
    private Long departmentId;
    private Long managerId;
}

