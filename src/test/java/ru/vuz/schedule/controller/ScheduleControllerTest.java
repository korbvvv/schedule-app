package ru.vuz.schedule.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import ru.vuz.schedule.entity.*;
import ru.vuz.schedule.repository.*;

import java.time.LocalTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ScheduleControllerTest {

    @Autowired private WebApplicationContext context;
    @Autowired private ScheduleRepository scheduleRepository;
    @Autowired private GroupRepository groupRepository;
    @Autowired private TeacherRepository teacherRepository;
    @Autowired private SubjectRepository subjectRepository;
    @Autowired private ClassTimeRepository classTimeRepository;
    @Autowired private UserRepository userRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private Group group;
    private Teacher teacher;
    private Subject subject;
    private ClassTime classTime;
    private Schedule saved;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        scheduleRepository.deleteAll();
        teacherRepository.deleteAll();
        subjectRepository.deleteAll();
        classTimeRepository.deleteAll();
        groupRepository.deleteAll();
        userRepository.deleteAll();

        group = groupRepository.save(new Group("ИВТ-101", "ФИТ", 1));

        User user = new User("teacher1", "pass", "t@t.com", "Иванов");
        user = userRepository.save(user);

        teacher = new Teacher("Кафедра", "Доктор", user);
        teacher = teacherRepository.save(teacher);

        subject = new Subject("Математика", 144, "Высшая математика");
        subject = subjectRepository.save(subject);

        classTime = new ClassTime(1, 1, LocalTime.of(9, 0), LocalTime.of(10, 30), "А-101");
        classTime = classTimeRepository.save(classTime);

        saved = new Schedule(1, "2024-2025", group, teacher, subject, classTime);
        saved = scheduleRepository.save(saved);
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/schedules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].semester").value(1));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/schedules/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.semester").value(1));
    }

    @Test
    void testCreate() throws Exception {
        Schedule s = new Schedule(2, "2025-2026", group, teacher, subject, classTime);

        mockMvc.perform(post("/api/schedules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(s)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.semester").value(2));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setSemester(3);

        mockMvc.perform(put("/api/schedules/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.semester").value(3));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/schedules/{id}", saved.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetByGroup() throws Exception {
        mockMvc.perform(get("/api/schedules/by-group/{groupId}", group.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].semester").value(1));
    }

    @Test
    void testGetByTeacher() throws Exception {
        mockMvc.perform(get("/api/schedules/by-teacher/{teacherId}", teacher.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetBySubject() throws Exception {
        mockMvc.perform(get("/api/schedules/by-subject/{subjectId}", subject.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testGetByGroupAndSemester() throws Exception {
        mockMvc.perform(get("/api/schedules/by-group-semester")
                        .param("groupId", group.getId().toString())
                        .param("semester", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].semester").value(1));
    }
}