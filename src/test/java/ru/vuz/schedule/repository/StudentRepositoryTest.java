package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.Student;
import ru.vuz.schedule.entity.User;
import ru.vuz.schedule.entity.Group;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GroupRepository groupRepository;

    private User testUser;
    private Group testGroup;

    @BeforeEach
    public void setUp() {
        studentRepository.deleteAll();
        userRepository.deleteAll();
        groupRepository.deleteAll();

        testUser = new User();
        testUser.setUsername("studentuser");
        testUser.setPassword("pass");
        testUser.setEmail("student@test.com");
        testUser = userRepository.save(testUser);

        testGroup = new Group();
        testGroup.setName("ТЕСТ-ГРУППА");
        testGroup.setFaculty("Тестовый факультет");
        testGroup.setYearOfStudy(1);
        testGroup = groupRepository.save(testGroup);
    }

    @Test
    public void testSaveStudent() {
        Student student = new Student();
        student.setStudentCardNumber("СБ-12345");
        student.setUser(testUser);
        student.setGroup(testGroup);

        Student saved = studentRepository.save(student);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStudentCardNumber()).isEqualTo("СБ-12345");
    }

    @Test
    public void testFindById() {
        Student student = new Student();
        student.setStudentCardNumber("СБ-111");
        student.setUser(testUser);
        student.setGroup(testGroup);
        Student saved = studentRepository.save(student);

        Student found = studentRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getStudentCardNumber()).isEqualTo("СБ-111");
    }

    @Test
    public void testFindAllStudents() {
        Student student = new Student();
        student.setStudentCardNumber("СБ-001");
        student.setUser(testUser);
        student.setGroup(testGroup);
        studentRepository.save(student);

        assertThat(studentRepository.findAll()).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testFindByGroupId() {
        Student student = new Student();
        student.setStudentCardNumber("СБ-222");
        student.setUser(testUser);
        student.setGroup(testGroup);
        studentRepository.save(student);

        assertThat(studentRepository.findByGroupId(testGroup.getId())).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testDeleteStudent() {
        Student student = new Student();
        student.setStudentCardNumber("СБ-333");
        student.setUser(testUser);
        student.setGroup(testGroup);
        Student saved = studentRepository.save(student);

        studentRepository.deleteById(saved.getId());

        assertThat(studentRepository.findById(saved.getId())).isEmpty();
    }
}