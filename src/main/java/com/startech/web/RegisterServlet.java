package com.startech.web;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.startech.service.UserService;
import lombok.RequiredArgsConstructor;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;


import java.io.IOException;

@WebServlet("/registerServlet")
@RequiredArgsConstructor
public class RegisterServlet extends HttpServlet {
    private final UserService userService;
    private JSONObject responseJson;


    private void registerUser(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String jsonString=request.getReader().readLine();
        JSONObject json= JSON.parseObject(jsonString);
        String username=json.getString("username");
        String password=json.getString("password");
        String checkCode=json.getString("checkCode");
        if(!checkCode.equalsIgnoreCase(request.getSession().getAttribute("checkCode").toString())){
            responseJson.put("err_msg","checkCodeError");
            return;
        }

        if(username==null||username.isEmpty()){
            responseJson.put("err_msg","usernameEmpty");
            return;
        }
        if(password==null|| password.isEmpty()){
            responseJson.put("err_msg","passwordEmpty");
            return;
        }
        boolean success=userService.register(username, password);
        System.out.println(success);
        if(!success) {
            responseJson.put("err_msg","usernameExist");
            return;
        }
        responseJson.put("success","true");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        responseJson=new JSONObject();
        registerUser(request, response);
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(responseJson.toJSONString());

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
