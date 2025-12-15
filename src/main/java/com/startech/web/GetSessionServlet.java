package com.startech.web;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/getSessionServlet")
public class GetSessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String jsonString=request.getReader().readLine();
        String key= JSON.parseObject(jsonString).getString("key");
        JSONObject responseJson=new JSONObject();

        responseJson.put("value",request.getSession().getAttribute(key));




        responseJson.put("success","true");
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(responseJson.toJSONString());

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}