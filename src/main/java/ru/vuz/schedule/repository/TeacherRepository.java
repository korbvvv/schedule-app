package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}