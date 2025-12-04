package com.korit.manage.mapper;

import com.korit.manage.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface UserMapper {
    void adduser(User user);
    Optional<User> getUserByUsername(String username);
    Optional<User> getUserByUserId(Integer id);
    int changePassword(User user);
    Optional<User> removeStudent(User user);
}
