package com.app.crm.service;

import com.app.crm.dto.ProjectCreateDTO;
import com.app.crm.model.Employee;
import com.app.crm.model.Project;
import com.app.crm.repository.EmployeeRepo;
import com.app.crm.repository.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    public Project createProject(ProjectCreateDTO dto) {

        if(projectRepo.existsByName(dto.getName())){
            throw new RuntimeException("Project Already exists");
        }

        Project project = new Project();
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus());

        return projectRepo.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepo.findAll();
    }
}

