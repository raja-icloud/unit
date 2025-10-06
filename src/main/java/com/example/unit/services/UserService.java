package com.example.unit.services;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.unit.models.User;


@Service
public class UserService {
    List<User> users = new ArrayList<>();

    public List<User> getAllUsers() {
        return users; // userRepos.findAll();
    }

    public User createUser(User user) {
        System.out.println("user = " + user);
        users.add(user);
        return user; // userRepos.save(user);
    }
}
