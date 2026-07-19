package com.taskly.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.taskly.demo.model.Task;
import com.taskly.demo.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    private Task task1;
    private Task task2;

    @BeforeEach
    void setUp() {
        task1 = new Task();
        task1.setId("1");
        task1.setTitle("Design System Audit");
        task1.setDescription("Review current UI components");
        task1.setStatus("todo");
        task1.setPriority("high");

        task2 = new Task();
        task2.setId("2");
        task2.setTitle("Client Onboarding Flow");
        task2.setDescription("Draft initial wireframes");
        task2.setStatus("inprogress");
        task2.setPriority("medium");
    }

    @Test
    void shouldGetAllTasks() throws Exception {
        Mockito.when(taskService.getAllTasks()).thenReturn(Arrays.asList(task1, task2));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id", is("1")))
                .andExpect(jsonPath("$[0].title", is("Design System Audit")))
                .andExpect(jsonPath("$[1].id", is("2")))
                .andExpect(jsonPath("$[1].status", is("inprogress")));
    }

    @Test
    void shouldCreateTask() throws Exception {
        Task inputTask = new Task();
        inputTask.setTitle("New Task");
        inputTask.setDescription("New Description");
        inputTask.setStatus("todo");
        inputTask.setPriority("low");

        Task savedTask = new Task();
        savedTask.setId("3");
        savedTask.setTitle("New Task");
        savedTask.setDescription("New Description");
        savedTask.setStatus("todo");
        savedTask.setPriority("low");

        Mockito.when(taskService.createTask(any(Task.class))).thenReturn(savedTask);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputTask)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is("3")))
                .andExpect(jsonPath("$.title", is("New Task")))
                .andExpect(jsonPath("$.status", is("todo")));
    }

    @Test
    void shouldNotCreateTaskWithInvalidTitle() throws Exception {
        Task inputTask = new Task();
        inputTask.setTitle(""); // Invalid empty title
        inputTask.setDescription("New Description");
        inputTask.setStatus("todo");
        inputTask.setPriority("low");

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputTask)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldMoveTask() throws Exception {
        Task updatedTask = new Task();
        updatedTask.setId("1");
        updatedTask.setTitle("Design System Audit");
        updatedTask.setDescription("Review current UI components");
        updatedTask.setStatus("inprogress");
        updatedTask.setPriority("high");

        Mockito.when(taskService.moveTask(eq("1"), eq("inprogress"))).thenReturn(Optional.of(updatedTask));

        mockMvc.perform(put("/api/tasks/1/status")
                        .param("status", "inprogress"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is("1")))
                .andExpect(jsonPath("$.status", is("inprogress")));
    }

    @Test
    void shouldReturnNotFoundWhenMovingNonExistentTask() throws Exception {
        Mockito.when(taskService.moveTask(eq("999"), eq("inprogress"))).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/tasks/999/status")
                        .param("status", "inprogress"))
                .andExpect(status().isNotFound());
    }
}
