package com.app.crm.service;
import com.app.crm.dto.DepartmentRequestDTO;
import com.app.crm.dto.DepartmentResponseDTO;
import com.app.crm.model.Department;
import com.app.crm.repository.DepartmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepo departmentRepo;

    public DepartmentResponseDTO addDepartment(DepartmentRequestDTO dto) {
        Department dept = new Department();
        dept.setName(dto.getName());
        dept.setDescription(dto.getDescription());
        dept.setCreatedBy(dto.getCreatedBy());
        dept.setCreatedAt(LocalDateTime.now());
        departmentRepo.save(dept);
        return mapToResponseDTO(dept);
    }

    public List<DepartmentResponseDTO> getAllDepartments(){
        List<Department> list = departmentRepo.findAll();
        List<DepartmentResponseDTO> dtoList = new ArrayList<>();
        for(Department dept : list){
            dtoList.add(mapToResponseDTO(dept));
        }
        return dtoList;
    }

    public DepartmentResponseDTO updateDepartment(Long did, DepartmentRequestDTO dto) {
        Department dept = departmentRepo.findById(did)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        dept.setName(dto.getName());
        dept.setDescription(dto.getDescription());

        departmentRepo.save(dept);
        return mapToResponseDTO(dept);
    }

    public String deleteDepartment(Long did) {
        departmentRepo.deleteById(did);
        return "Department deleted successfully.";
    }

    public DepartmentResponseDTO mapToResponseDTO(Department dept){
        if(dept == null)return null;

        DepartmentResponseDTO dto =new DepartmentResponseDTO();
        dto.setDid(dept.getDid());
        dto.setName(dept.getName());
        dto.setDescription(dept.getDescription());
        dto.setCreatedAt(dept.getCreatedAt());
        dto.setCreatedBy(dept.getCreatedBy());
        return dto;
    }
}
