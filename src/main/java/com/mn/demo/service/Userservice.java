package com.mn.demo.service;

import java.util.List;

import com.mn.demo.model.User;

public interface Userservice {

    User createUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
