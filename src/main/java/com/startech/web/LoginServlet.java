package com.startech.web;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.startech.pojo.User;
import com.startech.service.UserService;
import lombok.RequiredArgsConstructor;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Objects;

@WebServlet("/loginServlet")
@RequiredArgsConstructor
public class LoginServlet extends HttpServlet {
    private final UserService userService;
    private JSONObject responseJson;
    private HttpSession session;


    private void loginUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String jsonString=request.getReader().readLine();
        JSONObject json= JSON.parseObject(jsonString);
        String username=json.getString("username");
        String password=json.getString("password");
        String checkCode=json.getString("checkCode");
        String remember=json.getString("remember");

        User user =userService.login(username, password);
        if(user==null) {
            responseJson.put("err_msg","loginFailed");
            return;
        }
        responseJson.put("success","true");

        session.setAttribute("username",username);
        session.setAttribute("isLogin","true");


        if(remember.equals("true")){
            Cookie nameCookie = new Cookie("username", username);
            Cookie passwordCookie = new Cookie("password", password);
            Cookie rememberCookie = new Cookie("remember", "true");
            nameCookie.setMaxAge(60*60*24*7);
            passwordCookie.setMaxAge(60*60*24*7);
            rememberCookie.setMaxAge(60*60*24*7);
            response.addCookie(nameCookie);
            response.addCookie(passwordCookie);
            response.addCookie(rememberCookie);
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        responseJson=new JSONObject();
        session=request.getSession();
        loginUser(request, response);
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(responseJson.toJSONString());



    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
