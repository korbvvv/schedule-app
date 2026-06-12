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
import ru.vuz.schedule.entity.ClassTime;
import ru.vuz.schedule.repository.ClassTimeRepository;

import java.time.LocalTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class ClassTimeControllerTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ClassTimeRepository classTimeRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private ClassTime saved;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .build();

        objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        classTimeRepository.deleteAll();

        ClassTime ct = new ClassTime();
        ct.setDayOfWeek(1);
        ct.setLessonNumber(1);
        ct.setStartTime(LocalTime.of(9, 0));
        ct.setEndTime(LocalTime.of(10, 30));
        ct.setRoom("А-101");
        saved = classTimeRepository.save(ct);
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/class-times"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].room").value("А-101"));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/class-times/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.room").value("А-101"));
    }

    @Test
    void testGetByDay() throws Exception {
        mockMvc.perform(get("/api/class-times/by-day/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].dayOfWeek").value(1));
    }

    @Test
    void testCreate() throws Exception {
        ClassTime ct = new ClassTime();
        ct.setDayOfWeek(2);
        ct.setLessonNumber(2);
        ct.setStartTime(LocalTime.of(10, 40));
        ct.setEndTime(LocalTime.of(12, 10));
        ct.setRoom("Б-202");

        mockMvc.perform(post("/api/class-times")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(ct)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.room").value("Б-202"));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setRoom("В-303");

        mockMvc.perform(put("/api/class-times/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.room").value("В-303"));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/class-times/{id}", saved.getId()))
                .andExpect(status().isOk());
    }
}