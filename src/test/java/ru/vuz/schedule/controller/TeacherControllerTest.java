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
import ru.vuz.schedule.entity.Teacher;
import ru.vuz.schedule.entity.User;
import ru.vuz.schedule.repository.TeacherRepository;
import ru.vuz.schedule.repository.UserRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class TeacherControllerTest {

    @Autowired private WebApplicationContext context;
    @Autowired private TeacherRepository teacherRepository;
    @Autowired private UserRepository userRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private Teacher saved;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        objectMapper = new ObjectMapper();

        teacherRepository.deleteAll();
        userRepository.deleteAll();

        User user = new User("teacher1", "pass", "t@t.com", "Иванов");
        user = userRepository.save(user);

        saved = new Teacher("Кафедра информатики", "Доктор наук", user);
        saved = teacherRepository.save(saved);
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/teachers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].department").value("Кафедра информатики"));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/teachers/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value("Кафедра информатики"));
    }

    @Test
    void testCreate() throws Exception {
        User newUser = new User("teacher2", "pass", "t2@t.com", "Петров");
        newUser = userRepository.save(newUser);

        Teacher t = new Teacher("Кафедра математики", "Кандидат наук", newUser);

        mockMvc.perform(post("/api/teachers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(t)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value("Кафедра математики"));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setDepartment("Новая кафедра");

        mockMvc.perform(put("/api/teachers/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.department").value("Новая кафедра"));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/teachers/{id}", saved.getId()))
                .andExpect(status().isOk());
    }
}