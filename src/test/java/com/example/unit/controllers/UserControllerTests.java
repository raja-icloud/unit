package com.example.unit.controllers;

import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.unit.models.User;
import com.example.unit.services.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTests {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void firstApiTest() throws Exception {
        Mockito.when(userService.getAllUsers()).thenReturn(
                Arrays.asList(
                        new User(1L, "Raja", "raja@example.com"),
                        new User(2L, "Kumar", "kumar@example.com"),
                        new User(3L, "John Doe", "john.doe@example.com")
                )
        );

        mockMvc.perform(get("/api/users/getAllUsers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].name", is("Raja")));
    }

    @Test
    void createUserTest() throws Exception {
        User newUser = new User(1L, "Alice", "alice@example.com");
        Mockito.when(userService.createUser(Mockito.any(User.class))).thenReturn(newUser);

        String userJson = new ObjectMapper().writeValueAsString(newUser);
        mockMvc.perform(post("/api/users/createUser")
                        .contentType("application/json")
                        .content(userJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Alice")))
                .andExpect(jsonPath("$.email", is("alice@example.com")));
    }
}
