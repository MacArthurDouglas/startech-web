package com.startech.web;

import com.alibaba.fastjson2.JSONObject;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
import com.alibaba.fastjson2.JSON;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/getSessionsServlet")
public class GetSessionsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String jsonString=request.getReader().readLine();

        String[] keys= JSON.parseObject(jsonString, KeysData.class).getKeys();
        JSONObject responseJson=new JSONObject();


        for(String key:keys){
            responseJson.put(key,request.getSession().getAttribute(key));
        }



        responseJson.put("success","true");
        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(responseJson.toJSONString());

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
class KeysData{
    public String[] getKeys() {
        return keys;
    }

    public void setKeys(String[] keys) {
        this.keys = keys;
    }

    private String[] keys;

}