package com.korit.manage.repository;

import com.korit.manage.entity.User;
import com.korit.manage.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository {
    @Autowired
    private UserMapper userMapper;

    public void addUser(User user) {
        userMapper.adduser(user);
    }
    public Optional<User> getUserByUsername(String username) {
        return userMapper.getUserByUsername(username);
    }
    public Optional<User> getUserByUserId(Integer id) {
        return userMapper.getUserByUserId(id);
    }
    public int changePassword(User user) {
        return userMapper.changePassword(user);
    }
    public Optional<User> removeStudent(User user) {
        return userMapper.removeStudent(user);
    }
}
