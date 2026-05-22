package org.example.controller;

import org.example.service.UserService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public void CreateUser(String name) {
        userService.addUser(name);
    }

    public void findAll() {
        List<String> allUsers = userService.getUsers();
        System.out.println("All users: " + allUsers);
    }

}
