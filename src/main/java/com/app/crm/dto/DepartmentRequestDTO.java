package com.app.crm.dto;
import lombok.Data;

@Data
public class DepartmentRequestDTO {
    private String name;
    private String description;
    private Long createdBy;
}
