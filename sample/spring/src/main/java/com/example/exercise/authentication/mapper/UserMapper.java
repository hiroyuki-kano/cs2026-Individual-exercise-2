package com.example.exercise.authentication.mapper;

import com.example.exercise.authentication.entity.User;

import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {

    @Select("SELECT id,username FROM users WHERE username = #{username} AND password = #{password}")
    User findByUsernameAndPassword(User user);
}
