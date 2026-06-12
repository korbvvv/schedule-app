package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.ClassTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalTime;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class ClassTimeRepositoryTest {

    @Autowired
    private ClassTimeRepository classTimeRepository;

    @BeforeEach
    public void setUp() {
        classTimeRepository.deleteAll();
    }

    @Test
    public void testSaveClassTime() {
        ClassTime classTime = new ClassTime();
        classTime.setDayOfWeek(1);
        classTime.setLessonNumber(1);
        classTime.setStartTime(LocalTime.of(9, 0));
        classTime.setEndTime(LocalTime.of(10, 30));
        classTime.setRoom("А-101");

        ClassTime saved = classTimeRepository.save(classTime);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getDayOfWeek()).isEqualTo(1);
        assertThat(saved.getRoom()).isEqualTo("А-101");
    }

    @Test
    public void testFindById() {
        ClassTime classTime = new ClassTime();
        classTime.setDayOfWeek(2);
        classTime.setLessonNumber(2);
        classTime.setStartTime(LocalTime.of(10, 40));
        classTime.setEndTime(LocalTime.of(12, 10));
        classTime.setRoom("Б-202");
        ClassTime saved = classTimeRepository.save(classTime);

        ClassTime found = classTimeRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getRoom()).isEqualTo("Б-202");
    }

    @Test
    public void testFindByDayOfWeek() {
        ClassTime classTime = new ClassTime();
        classTime.setDayOfWeek(3);
        classTime.setLessonNumber(1);
        classTime.setStartTime(LocalTime.of(9, 0));
        classTime.setEndTime(LocalTime.of(10, 30));
        classTime.setRoom("В-303");
        classTimeRepository.save(classTime);

        assertThat(classTimeRepository.findByDayOfWeek(3)).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testFindByRoom() {
        ClassTime classTime = new ClassTime();
        classTime.setDayOfWeek(4);
        classTime.setLessonNumber(1);
        classTime.setStartTime(LocalTime.of(9, 0));
        classTime.setEndTime(LocalTime.of(10, 30));
        classTime.setRoom("Г-404");
        classTimeRepository.save(classTime);

        assertThat(classTimeRepository.findByRoom("Г-404")).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testDeleteClassTime() {
        ClassTime classTime = new ClassTime();
        classTime.setDayOfWeek(5);
        classTime.setLessonNumber(1);
        classTime.setStartTime(LocalTime.of(9, 0));
        classTime.setEndTime(LocalTime.of(10, 30));
        classTime.setRoom("Д-505");
        ClassTime saved = classTimeRepository.save(classTime);

        classTimeRepository.deleteById(saved.getId());

        assertThat(classTimeRepository.findById(saved.getId())).isEmpty();
    }
}