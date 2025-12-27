package com.example.project.service;

import java.util.List;
import com.example.project.model.User;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getById(Long id);

    User updateUser(Long id, User user);
}
