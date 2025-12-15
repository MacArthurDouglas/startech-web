package com.startech.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.startech.mapper.UserMapper;
import com.startech.pojo.User;
import com.startech.util.SqlSessionFactoryUtils;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService extends ServiceImpl<UserMapper, User> {
//    SqlSessionFactory sqlSessionFactory= SqlSessionFactoryUtils.getSqlSessionFactory();

    private final UserMapper userMapper;
    public boolean register(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        User u = userMapper.selectByUsername(user.getUsername());
        if (u != null) {
            return false;
        }
        userMapper.addUser(user);
        return true;

    }
    public User login(String username, String password) {
        User user;
        System.out.println(username);
        System.out.println(password);
//        try (SqlSession sqlSession = sqlSessionFactory.openSession()) {
//            UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
//            user=userMapper.select(username,password);
//            if(user==null){
//                return null;
//            }
//
//        }
        user=userMapper.select(username,password);
        if(user==null){
            return null;
        }
        return user;

    }
}
