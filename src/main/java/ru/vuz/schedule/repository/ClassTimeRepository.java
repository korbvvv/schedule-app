package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.ClassTime;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClassTimeRepository extends JpaRepository<ClassTime, Long> {
    List<ClassTime> findByDayOfWeek(Integer dayOfWeek);
    List<ClassTime> findByRoom(String room);
}