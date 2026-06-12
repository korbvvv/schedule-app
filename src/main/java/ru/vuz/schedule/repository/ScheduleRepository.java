package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    List<Schedule> findByGroupId(Long groupId);
    List<Schedule> findByTeacherId(Long teacherId);
    List<Schedule> findBySubjectId(Long subjectId);

    @Query("SELECT s FROM Schedule s WHERE s.group.id = :groupId AND s.semester = :semester")
    List<Schedule> findScheduleByGroupAndSemester(@Param("groupId") Long groupId, @Param("semester") Integer semester);
}