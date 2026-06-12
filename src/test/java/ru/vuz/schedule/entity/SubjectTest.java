package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class SubjectTest {

    @Test
    public void testSubjectBuilder() {
        Subject subject = new Subject();
        subject.setId(1L);
        subject.setName("Математика");
        subject.setHoursTotal(144);
        subject.setDescription("Высшая математика");

        assertThat(subject.getId()).isEqualTo(1L);
        assertThat(subject.getName()).isEqualTo("Математика");
        assertThat(subject.getHoursTotal()).isEqualTo(144);
        assertThat(subject.getDescription()).isEqualTo("Высшая математика");
    }

    @Test
    public void testSubjectConstructor() {
        Subject subject = new Subject("Физика", 108, "Общая физика");

        assertThat(subject.getName()).isEqualTo("Физика");
        assertThat(subject.getHoursTotal()).isEqualTo(108);
        assertThat(subject.getDescription()).isEqualTo("Общая физика");
    }
}