package com.startech.service;

import com.startech.mapper.UserMapper;
import com.startech.pojo.User;
import com.startech.util.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

public class UserService {
    SqlSessionFactory sqlSessionFactory= SqlSessionFactoryUtils.getSqlSessionFactory();

    public boolean register(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            User u = userMapper.selectByUsername(user.getUsername());
            if (u != null) {
                return false;
            }
            userMapper.addUser(user);
            sqlSession.commit();
        }
        return true;

    }
    public User login(String username, String password) {
        User user;
        System.out.println(username);
        System.out.println(password);
        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
            user=userMapper.select(username,password);
            if(user==null){
                return null;
            }

        }
        return user;

    }
}
