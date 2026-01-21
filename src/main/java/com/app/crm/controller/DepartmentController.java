package com.app.crm.controller;
import com.app.crm.dto.DepartmentRequestDTO;
import com.app.crm.dto.DepartmentResponseDTO;
import com.app.crm.model.Department;
import com.app.crm.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/admin/departments")
    public ResponseEntity<DepartmentResponseDTO> createDepartment(@RequestBody DepartmentRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(departmentService.addDepartment(dto));
    }

    @GetMapping("/hr/departments")
    public ResponseEntity<List<DepartmentResponseDTO>>  getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PutMapping("/admin/departments/{did}")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(
            @PathVariable Long did,
            @RequestBody DepartmentRequestDTO dto) {

        return ResponseEntity.ok(departmentService.updateDepartment(did, dto));
    }

    @DeleteMapping("/admin/departments/{did}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long did) {
        return ResponseEntity.ok(departmentService.deleteDepartment(did));
    }
}
