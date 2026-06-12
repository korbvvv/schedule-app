package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class StudentTest {

    @Test
    public void testStudentBuilder() {
        Student student = new Student();
        student.setId(1L);
        student.setStudentCardNumber("СБ-12345");

        User user = new User();
        user.setId(1L);
        student.setUser(user);

        Group group = new Group();
        group.setId(1L);
        student.setGroup(group);

        assertThat(student.getId()).isEqualTo(1L);
        assertThat(student.getStudentCardNumber()).isEqualTo("СБ-12345");
        assertThat(student.getUser().getId()).isEqualTo(1L);
        assertThat(student.getGroup().getId()).isEqualTo(1L);
    }

    @Test
    public void testStudentConstructor() {
        User user = new User();
        Group group = new Group();
        Student student = new Student("СБ-54321", user, group);

        assertThat(student.getStudentCardNumber()).isEqualTo("СБ-54321");
        assertThat(student.getUser()).isEqualTo(user);
        assertThat(student.getGroup()).isEqualTo(group);
    }
}