package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class TeacherTest {

    @Test
    public void testTeacherBuilder() {
        Teacher teacher = new Teacher();
        teacher.setId(1L);
        teacher.setDepartment("Кафедра информатики");
        teacher.setAcademicDegree("Кандидат наук");

        User user = new User();
        user.setId(1L);
        teacher.setUser(user);

        assertThat(teacher.getId()).isEqualTo(1L);
        assertThat(teacher.getDepartment()).isEqualTo("Кафедра информатики");
        assertThat(teacher.getAcademicDegree()).isEqualTo("Кандидат наук");
        assertThat(teacher.getUser().getId()).isEqualTo(1L);
    }

    @Test
    public void testTeacherConstructor() {
        User user = new User();
        Teacher teacher = new Teacher("Кафедра математики", "Доктор наук", user);

        assertThat(teacher.getDepartment()).isEqualTo("Кафедра математики");
        assertThat(teacher.getAcademicDegree()).isEqualTo("Доктор наук");
        assertThat(teacher.getUser()).isEqualTo(user);
    }
}