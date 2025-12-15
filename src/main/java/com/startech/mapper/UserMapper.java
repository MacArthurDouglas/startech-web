package com.startech.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.startech.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

public interface UserMapper extends BaseMapper<User> {
    User selectByUsername(@Param("username")String username);
    void addUser(User user);

    User select(@Param("username")String username,@Param("password") String password);
}
