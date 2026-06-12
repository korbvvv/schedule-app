package ru.vuz.schedule.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import ru.vuz.schedule.entity.Group;
import ru.vuz.schedule.entity.Student;
import ru.vuz.schedule.entity.User;
import ru.vuz.schedule.repository.GroupRepository;
import ru.vuz.schedule.repository.StudentRepository;
import ru.vuz.schedule.repository.UserRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class StudentControllerTest {

    @Autowired private WebApplicationContext context;
    @Autowired private StudentRepository studentRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private GroupRepository groupRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private Student saved;
    private Group group;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        objectMapper = new ObjectMapper();

        studentRepository.deleteAll();
        userRepository.deleteAll();
        groupRepository.deleteAll();

        group = groupRepository.save(new Group("ИВТ-101", "ФИТ", 1));

        User user = new User("student1", "pass", "s@s.com", "Петров");
        user = userRepository.save(user);

        saved = new Student("СБ-001", user, group);
        saved = studentRepository.save(saved);
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentCardNumber").value("СБ-001"));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/students/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentCardNumber").value("СБ-001"));
    }

    @Test
    void testGetByGroup() throws Exception {
        mockMvc.perform(get("/api/students/by-group/{groupId}", group.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentCardNumber").value("СБ-001"));
    }

    @Test
    void testCreate() throws Exception {
        User newUser = new User("student2", "pass", "s2@s.com", "Сидоров");
        newUser = userRepository.save(newUser);

        Student s = new Student("СБ-002", newUser, group);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(s)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentCardNumber").value("СБ-002"));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setStudentCardNumber("СБ-999");

        mockMvc.perform(put("/api/students/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentCardNumber").value("СБ-999"));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/students/{id}", saved.getId()))
                .andExpect(status().isOk());
    }
}