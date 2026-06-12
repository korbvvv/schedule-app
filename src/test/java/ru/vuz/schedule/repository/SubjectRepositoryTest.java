package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Subject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class SubjectRepositoryTest {

    @Autowired
    private SubjectRepository subjectRepository;

    @BeforeEach
    public void setUp() {
        subjectRepository.deleteAll();
    }

    @Test
    public void testSaveSubject() {
        Subject subject = new Subject();
        subject.setName("Математика" + System.currentTimeMillis());
        subject.setHoursTotal(144);
        subject.setDescription("Высшая математика");

        Subject saved = subjectRepository.save(subject);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Математика_TEST");
        assertThat(saved.getHoursTotal()).isEqualTo(144);
    }

    @Test
    public void testFindById() {
        Subject subject = new Subject();
        subject.setName("Физика");
        subject.setHoursTotal(108);
        Subject saved = subjectRepository.save(subject);

        Subject found = subjectRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Физика");
    }

    @Test
    public void testFindByName() {
        Subject subject = new Subject();
        subject.setName("Уникальный предмет");
        subject.setHoursTotal(72);
        subjectRepository.save(subject);

        Subject found = subjectRepository.findByName("Уникальный предмет").orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getName()).isEqualTo("Уникальный предмет");
    }

    @Test
    public void testFindAllSubjects() {
        Subject subject1 = new Subject();
        subject1.setName("Предмет-1");
        subjectRepository.save(subject1);

        Subject subject2 = new Subject();
        subject2.setName("Предмет-2");
        subjectRepository.save(subject2);

        assertThat(subjectRepository.findAll()).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    public void testDeleteSubject() {
        Subject subject = new Subject();
        subject.setName("Удаляемый предмет");
        Subject saved = subjectRepository.save(subject);

        subjectRepository.deleteById(saved.getId());

        assertThat(subjectRepository.findById(saved.getId())).isEmpty();
    }
}