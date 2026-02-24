package com.test.management.service;

import com.test.management.entity.User;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    User getUserByUsername(String username);
    List<User> getAllUsers();
}
