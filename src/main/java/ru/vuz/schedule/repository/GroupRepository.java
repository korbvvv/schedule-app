package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {

}