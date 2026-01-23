package com.app.crm.controller;
import com.app.crm.dto.EmployeeCreateDTO;
import com.app.crm.dto.EmployeeResponseDTO;
import com.app.crm.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(
            @RequestBody EmployeeCreateDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(employeeService.addEmployee(dto));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.allEmployees());
    }


    @PostMapping("/assign/{projectId}/{employeeId}")
    public ResponseEntity<String> assignProject(
            @PathVariable Long projectId,
            @PathVariable Long employeeId,
            @RequestParam boolean isManager){

        return ResponseEntity.ok(
                employeeService.assignProject(projectId, employeeId, isManager)
        );
    }
}
