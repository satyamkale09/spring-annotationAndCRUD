package org.example.service;

import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void addUser(String user) {
        userRepository.addUser(user);
    }

    public List<String>  getUsers() {
        return userRepository.getUsers();
    }

}
