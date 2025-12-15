package com.startech.mapper;

import com.startech.pojo.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User selectByUsername(@Param("username")String username);
    void addUser(User user);

    User select(@Param("username")String username,@Param("password") String password);
}
