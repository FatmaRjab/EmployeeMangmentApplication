package org.iset.repositories;

import org.iset.entities.Employee;
import org.iset.entities.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("select p from Project p where p.name like :kw")
    List<Project> searchProject(@Param("kw") String name);
}
