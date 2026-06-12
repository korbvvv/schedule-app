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
import ru.vuz.schedule.entity.Subject;
import ru.vuz.schedule.repository.SubjectRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class SubjectControllerTest {

    @Autowired private WebApplicationContext context;
    @Autowired private SubjectRepository subjectRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private Subject saved;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
        objectMapper = new ObjectMapper();

        subjectRepository.deleteAll();

        saved = subjectRepository.save(new Subject("Математика", 144, "Высшая математика"));
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/subjects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Математика"));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/subjects/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Математика"));
    }

    @Test
    void testGetByName() throws Exception {
        mockMvc.perform(get("/api/subjects/by-name/{name}", "Математика"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Математика"));
    }

    @Test
    void testCreate() throws Exception {
        Subject s = new Subject("Физика", 108, "Общая физика");

        mockMvc.perform(post("/api/subjects")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(s)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Физика"));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setName("Алгебра");

        mockMvc.perform(put("/api/subjects/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Алгебра"));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/subjects/{id}", saved.getId()))
                .andExpect(status().isOk());
    }
}