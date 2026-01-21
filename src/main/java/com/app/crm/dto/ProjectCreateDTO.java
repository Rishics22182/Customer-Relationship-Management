package com.app.crm.dto;

import com.app.crm.enums.ProjectStatus;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ProjectCreateDTO {

    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private ProjectStatus status;

}
