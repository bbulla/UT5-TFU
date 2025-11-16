package com.example.demo.users.service;

import com.example.demo.users.entity.User;

import java.util.List;

public interface IUserService {

    List<User> getAll();

    User getById(Long id);

    User create(User user);

    void delete(Long id);
}
