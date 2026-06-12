package ru.vuz.schedule.repository;

import ru.vuz.schedule.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalTime;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class ScheduleRepositoryTest {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassTimeRepository classTimeRepository;

    @Autowired
    private UserRepository userRepository;

    private Group testGroup;
    private Teacher testTeacher;
    private Subject testSubject;
    private ClassTime testClassTime;

    @BeforeEach
    public void setUp() {
        scheduleRepository.deleteAll();
        groupRepository.deleteAll();
        teacherRepository.deleteAll();
        subjectRepository.deleteAll();
        classTimeRepository.deleteAll();
        userRepository.deleteAll();

        testGroup = new Group();
        testGroup.setName("ТЕСТ-ГРУППА");
        testGroup.setFaculty("ФИТ");
        testGroup.setYearOfStudy(1);
        testGroup = groupRepository.save(testGroup);

        User teacherUser = new User();
        teacherUser.setUsername("teacher");
        teacherUser.setPassword("pass");
        teacherUser.setEmail("teacher@test.com");
        teacherUser = userRepository.save(teacherUser);

        testTeacher = new Teacher();
        testTeacher.setDepartment("Тестовая кафедра");
        testTeacher.setAcademicDegree("Кандидат наук");
        testTeacher.setUser(teacherUser);
        testTeacher = teacherRepository.save(testTeacher);

        testSubject = new Subject();
        testSubject.setName("Тестовый предмет");
        testSubject.setHoursTotal(100);
        testSubject = subjectRepository.save(testSubject);

        testClassTime = new ClassTime();
        testClassTime.setDayOfWeek(1);
        testClassTime.setLessonNumber(1);
        testClassTime.setStartTime(LocalTime.of(9, 0));
        testClassTime.setEndTime(LocalTime.of(10, 30));
        testClassTime.setRoom("А-101");
        testClassTime = classTimeRepository.save(testClassTime);
    }

    @Test
    public void testSaveSchedule() {
        Schedule schedule = new Schedule();
        schedule.setSemester(1);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);

        Schedule saved = scheduleRepository.save(schedule);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getSemester()).isEqualTo(1);
        assertThat(saved.getAcademicYear()).isEqualTo("2024-2025");
    }

    @Test
    public void testFindById() {
        Schedule schedule = new Schedule();
        schedule.setSemester(2);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        Schedule saved = scheduleRepository.save(schedule);

        Schedule found = scheduleRepository.findById(saved.getId()).orElse(null);

        assertThat(found).isNotNull();
        assertThat(found.getSemester()).isEqualTo(2);
    }

    @Test
    public void testFindByGroupId() {
        Schedule schedule = new Schedule();
        schedule.setSemester(3);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        scheduleRepository.save(schedule);

        assertThat(scheduleRepository.findByGroupId(testGroup.getId())).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testFindByTeacherId() {
        Schedule schedule = new Schedule();
        schedule.setSemester(4);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        scheduleRepository.save(schedule);

        assertThat(scheduleRepository.findByTeacherId(testTeacher.getId())).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testFindBySubjectId() {
        Schedule schedule = new Schedule();
        schedule.setSemester(5);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        scheduleRepository.save(schedule);

        assertThat(scheduleRepository.findBySubjectId(testSubject.getId())).hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testFindByGroupAndSemester() {
        Schedule schedule = new Schedule();
        schedule.setSemester(1);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        scheduleRepository.save(schedule);

        assertThat(scheduleRepository.findScheduleByGroupAndSemester(testGroup.getId(), 1))
                .hasSizeGreaterThanOrEqualTo(1);
    }

    @Test
    public void testDeleteSchedule() {
        Schedule schedule = new Schedule();
        schedule.setSemester(1);
        schedule.setAcademicYear("2024-2025");
        schedule.setGroup(testGroup);
        schedule.setTeacher(testTeacher);
        schedule.setSubject(testSubject);
        schedule.setClassTime(testClassTime);
        Schedule saved = scheduleRepository.save(schedule);

        scheduleRepository.deleteById(saved.getId());

        assertThat(scheduleRepository.findById(saved.getId())).isEmpty();
    }
}