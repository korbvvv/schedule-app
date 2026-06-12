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
import ru.vuz.schedule.repository.GroupRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class GroupControllerTest {

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private GroupRepository groupRepository;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private Group saved;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .webAppContextSetup(context)
                .build();
        objectMapper = new ObjectMapper();

        groupRepository.deleteAll();

        Group g = new Group();
        g.setName("ИВТ-101");
        g.setFaculty("ФИТ");
        g.setYearOfStudy(1);
        saved = groupRepository.save(g);
    }

    @Test
    void testGetAll() throws Exception {
        mockMvc.perform(get("/api/groups"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("ИВТ-101"));
    }

    @Test
    void testGetById() throws Exception {
        mockMvc.perform(get("/api/groups/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("ИВТ-101"));
    }

    @Test
    void testCreate() throws Exception {
        Group g = new Group();
        g.setName("ИВТ-202");
        g.setFaculty("ФИТ");
        g.setYearOfStudy(2);

        mockMvc.perform(post("/api/groups")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(g)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("ИВТ-202"));
    }

    @Test
    void testUpdate() throws Exception {
        saved.setFaculty("ФМФ");

        mockMvc.perform(put("/api/groups/{id}", saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.faculty").value("ФМФ"));
    }

    @Test
    void testDelete() throws Exception {
        mockMvc.perform(delete("/api/groups/{id}", saved.getId()))
                .andExpect(status().isOk());
    }
}