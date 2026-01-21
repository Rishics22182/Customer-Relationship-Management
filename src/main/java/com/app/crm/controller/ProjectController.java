package com.app.crm.controller;

import com.app.crm.dto.ProjectCreateDTO;
import com.app.crm.model.Project;
import com.app.crm.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> create(@RequestBody ProjectCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(projectService.createProject(dto));
    }
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects(){
        return ResponseEntity.ok(projectService.getAllProjects());
    }
}
