package ru.vuz.schedule.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.assertj.core.api.Assertions.assertThat;

public class ClassTimeTest {

    @Test
    public void testClassTimeBuilder() {
        ClassTime classTime = new ClassTime();
        classTime.setId(1L);
        classTime.setDayOfWeek(1);
        classTime.setLessonNumber(1);
        classTime.setStartTime(LocalTime.of(9, 0));
        classTime.setEndTime(LocalTime.of(10, 30));
        classTime.setRoom("А-101");

        assertThat(classTime.getId()).isEqualTo(1L);
        assertThat(classTime.getDayOfWeek()).isEqualTo(1);
        assertThat(classTime.getLessonNumber()).isEqualTo(1);
        assertThat(classTime.getStartTime()).isEqualTo(LocalTime.of(9, 0));
        assertThat(classTime.getEndTime()).isEqualTo(LocalTime.of(10, 30));
        assertThat(classTime.getRoom()).isEqualTo("А-101");
    }

    @Test
    public void testClassTimeConstructor() {
        ClassTime classTime = new ClassTime(2, 2, LocalTime.of(10, 40), LocalTime.of(12, 10), "Б-202");

        assertThat(classTime.getDayOfWeek()).isEqualTo(2);
        assertThat(classTime.getLessonNumber()).isEqualTo(2);
        assertThat(classTime.getStartTime()).isEqualTo(LocalTime.of(10, 40));
        assertThat(classTime.getEndTime()).isEqualTo(LocalTime.of(12, 10));
        assertThat(classTime.getRoom()).isEqualTo("Б-202");
    }
}