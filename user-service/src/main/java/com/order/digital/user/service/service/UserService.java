package com.order.digital.user.service.service;

import com.order.digital.user.service.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUser(Long id);
    List<User> getAllUsers();
}
