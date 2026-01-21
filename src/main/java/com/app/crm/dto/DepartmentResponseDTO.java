package com.app.crm.dto;
import lombok.*;
import java.time.LocalDateTime;

@Data
public class DepartmentResponseDTO {
    private Long did;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private Long createdBy;
}
