package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Teacher;
import ru.vuz.schedule.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class TeacherRepositoryTest {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    public void setUp() {
        teacherRepository.deleteAll();
        userRepository.deleteAll();

        testUser = new User();
        testUser.setUsername("teacheruser");
        testUser.setPassword("pass");
        testUser.setEmail("teacher@test.com");
        testUser.setFullName("Иван Петрович");
        testUser = userRepository.save(testUser);
    }

    @Test
    public void testSaveTeacher() {
        Teacher teacher = new Teacher();
        teacher.setDepartment("Кафедра информатики");
        teacher.setAcademicDegree("Кандидат наук");
        teacher.setUser(testUser);

        Teacher saved = teacherRepository.save(teacher);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getDepartment()).isEqualTo("Кафедра информатики");
    }

    @Test
    public void testFindById() {
        Teacher teacher = new Teacher();
        teacher.setDepartment("Кафедра математики");
        teacher.setAcademicDegree("Доктор наук");
        teacher.setUser(testUser);
        Teacher saved = teacherRepository.save(teacher);

        Teacher found = teacherRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getDepartment()).isEqualTo("Кафедра математики");
    }

    @Test
    public void testFindAllTeachers() {
        Teacher teacher = new Teacher();
        teacher.setDepartment("Кафедра физики");
        teacher.setUser(testUser);
        teacherRepository.save(teacher);

        assertThat(teacherRepository.findAll()).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testUpdateTeacher() {
        Teacher teacher = new Teacher();
        teacher.setDepartment("Старая кафедра");
        teacher.setUser(testUser);
        Teacher saved = teacherRepository.save(teacher);

        saved.setDepartment("Новая кафедра");
        Teacher updated = teacherRepository.save(saved);

        assertThat(updated.getDepartment()).isEqualTo("Новая кафедра");
    }

    @Test
    public void testDeleteTeacher() {
        Teacher teacher = new Teacher();
        teacher.setDepartment("Кафедра для удаления");
        teacher.setUser(testUser);
        Teacher saved = teacherRepository.save(teacher);

        teacherRepository.deleteById(saved.getId());

        assertThat(teacherRepository.findById(saved.getId())).isEmpty();
    }
}