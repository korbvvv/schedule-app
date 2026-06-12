package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ScheduleTest {

    @Test
    public void testScheduleBuilder() {
        Schedule schedule = new Schedule();
        schedule.setId(1L);
        schedule.setSemester(1);
        schedule.setAcademicYear("2024-2025");

        Group group = new Group();
        group.setId(1L);
        schedule.setGroup(group);

        Teacher teacher = new Teacher();
        teacher.setId(1L);
        schedule.setTeacher(teacher);

        Subject subject = new Subject();
        subject.setId(1L);
        schedule.setSubject(subject);

        ClassTime classTime = new ClassTime();
        classTime.setId(1L);
        schedule.setClassTime(classTime);

        assertThat(schedule.getId()).isEqualTo(1L);
        assertThat(schedule.getSemester()).isEqualTo(1);
        assertThat(schedule.getAcademicYear()).isEqualTo("2024-2025");
        assertThat(schedule.getGroup().getId()).isEqualTo(1L);
        assertThat(schedule.getTeacher().getId()).isEqualTo(1L);
        assertThat(schedule.getSubject().getId()).isEqualTo(1L);
        assertThat(schedule.getClassTime().getId()).isEqualTo(1L);
    }

    @Test
    public void testScheduleConstructor() {
        Group group = new Group();
        Teacher teacher = new Teacher();
        Subject subject = new Subject();
        ClassTime classTime = new ClassTime();

        Schedule schedule = new Schedule(2, "2025-2026", group, teacher, subject, classTime);

        assertThat(schedule.getSemester()).isEqualTo(2);
        assertThat(schedule.getAcademicYear()).isEqualTo("2025-2026");
        assertThat(schedule.getGroup()).isEqualTo(group);
        assertThat(schedule.getTeacher()).isEqualTo(teacher);
        assertThat(schedule.getSubject()).isEqualTo(subject);
        assertThat(schedule.getClassTime()).isEqualTo(classTime);
    }
}