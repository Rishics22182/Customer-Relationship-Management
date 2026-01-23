package com.app.crm.service;
import com.app.crm.dto.EmployeeCreateDTO;
import com.app.crm.dto.EmployeeResponseDTO;
import com.app.crm.enums.Role;
import com.app.crm.model.Department;
import com.app.crm.model.Employee;
import com.app.crm.model.Project;
import com.app.crm.model.User;
import com.app.crm.repository.DepartmentRepo;
import com.app.crm.repository.EmployeeRepo;
import com.app.crm.repository.ProjectRepo;
import com.app.crm.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private DepartmentRepo departmentRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProjectRepo projectRepo;

    public EmployeeResponseDTO addEmployee(EmployeeCreateDTO dto){
        if(employeeRepo.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User u = new User();
        u.setUsername(dto.getUsername());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setRole(Role.EMPLOYEE);
        userRepo.save(u);

        Employee e = new Employee();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e.setPhone(dto.getPhone());
        e.setDesignation(dto.getDesignation());
        e.setStatus(dto.getStatus());
        e.setJoiningDate(dto.getJoiningDate());
        e.setSalary(dto.getSalary());
        e.setUser(u);
        if(dto.getDepartmentId() != null){
            Department d = departmentRepo.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            e.setDepartment(d);
        }
        if(dto.getManagerId() != null){
            Employee m = employeeRepo.findById(dto.getManagerId())
                    .orElseThrow(() -> new RuntimeException("Manger not found"));
            e.setManager(m);
        }

        employeeRepo.save(e);
        return mapToResponse(e);
    }

    public List<EmployeeResponseDTO> allEmployees(){
        List<EmployeeResponseDTO> list = new ArrayList<>();
        for(Employee emp : employeeRepo.findAll()){
            list.add(mapToResponse(emp));
        }
        return list;
    }


    private EmployeeResponseDTO mapToResponse(Employee e){
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setEid(e.getEid());
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setPhone(e.getPhone());
        dto.setDesignation(e.getDesignation());
        dto.setStatus(e.getStatus());
        dto.setJoiningDate(e.getJoiningDate());
        dto.setSalary(e.getSalary());
        if(e.getDepartment() != null)
            dto.setDepartmentId(e.getDepartment().getDid());

        if(e.getManager() != null)
            dto.setManagerId(e.getManager().getEid());
        return dto;
    }

    public String assignProject(Long projectId, Long employeeId, boolean isManager){

        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.getProjects().add(project);

        if(isManager){
            project.setManager(employee);
        }

        employeeRepo.save(employee);
        return "Project assigned successfully";
    }
}
