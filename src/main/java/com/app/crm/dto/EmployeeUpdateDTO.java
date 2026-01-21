package com.app.crm.dto;
import com.app.crm.enums.EmployeeStatus;
import lombok.Data;

@Data
public class EmployeeUpdateDTO {
    private String phone;
    private String designation;
    private EmployeeStatus status;
    private double salary;
    private Long departmentId;
}
