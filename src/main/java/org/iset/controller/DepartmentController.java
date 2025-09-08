package org.iset.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.DepartmentDTO;
import org.iset.dtos.EmployeeDTO;
import org.iset.exceptions.DepartmentNotFoundException;
import org.iset.exceptions.EmployeeNotFoundException;
import org.iset.services.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class DepartmentController {
    private DepartmentService departmentService;
    @PostMapping("/department")
    public DepartmentDTO saveDepartment(@RequestBody DepartmentDTO departmentDTO) {
        return departmentService.save(departmentDTO);
    }

    @GetMapping("/departmentList")
    public List<DepartmentDTO> getDepartments() {
        return departmentService.listDepartment();

    }
    @PutMapping("/department/{departmentId}")
    public DepartmentDTO updateDepartment(@PathVariable Long departmentId, @RequestBody DepartmentDTO departmentDTO) {
        departmentDTO.setId(departmentId);
        return departmentService.save(departmentDTO);
    }
    @GetMapping("/department/search")
    public List<DepartmentDTO> searchDepartment(@RequestParam(name = "name", defaultValue = "") String name) {
        return departmentService.searchDepartment("%" + name + "%");
    }
    @DeleteMapping("/department/{id}")
    public void deleteDepartment(@PathVariable Long id) {

        departmentService.deleteDepartment(id);
    }
    @GetMapping("/department/{id}")
    public DepartmentDTO getDepartment(@PathVariable(name = "id") Long departmentId) throws DepartmentNotFoundException {
        return departmentService.getDepartment(departmentId);
    }
}
