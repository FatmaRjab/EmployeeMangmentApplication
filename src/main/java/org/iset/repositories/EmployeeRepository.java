package org.iset.repositories;

import org.iset.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("select e from Employee e where e.name like :kw")
    List<Employee> searchEmployee(@Param("kw") String name);

    @Query("select e from Employee e where e.department.id = :departmentId")
    List<Employee> getEmployeeByDepartment(@Param("departmentId")Long departmentId);
    @Query("select e from Employee e where e.meeting.id = :meetingId")
    List<Employee> addEmployeeToMeeting(@Param("meetingId")Long meetingId);
}
