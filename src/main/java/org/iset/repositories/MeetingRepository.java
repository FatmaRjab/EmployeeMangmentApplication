package org.iset.repositories;

import org.iset.entities.Employee;
import org.iset.entities.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MeetingRepository extends JpaRepository<Meeting, Long> {
    @Query("select m from Meeting m where m.name like :kw")

    List<Meeting> searchMeeting(@Param("kw") String name);
}
