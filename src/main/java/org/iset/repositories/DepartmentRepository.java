package org.iset.repositories;

import org.iset.entities.Department;
import org.iset.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    @Query("select d from Department d where d.name like :kw")
    List<Department> searchDepartment(@Param("kw") String name);
}
