package com.akul.taskmanager.controller;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


/**
 * TestControllerIT.java.
 *
 * @author Andrii Kulynych
 * @since 6/24/2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Sql(scripts = "/sql/cleanup.sql",
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql( scripts = "/sql/data.sql",
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
class TaskControllerIT {

    @Autowired
    private MockMvc mockMvc;


    @Test
    void createAndGetTask() throws Exception {

        String response = mockMvc.perform(post("/api/v1/tasks")
                        .with(httpBasic("user", "1234"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                    {
                        "taskName": "Fix bug",
                        "taskDescription": "NullPointerException",
                        "userId": 1
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.taskName").value("Fix bug"))
                .andReturn()
                .getResponse()
                .getContentAsString();


        Long taskId = new ObjectMapper()
                .readTree(response)
                .get("taskId")
                .asLong();

        mockMvc.perform(get("/api/v1/tasks/" + taskId)
                        .with(httpBasic("user", "1234")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskName").value("Fix bug"))
                .andExpect(jsonPath("$.taskDescription").value("NullPointerException"));
    }
}
