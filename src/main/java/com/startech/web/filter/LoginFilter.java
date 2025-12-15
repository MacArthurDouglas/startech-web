package com.startech.web.filter;

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//import jakarta.servlet.*;
//import jakarta.servlet.annotation.WebFilter;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/*")
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String[] allowedUrls={"/login.html","/imgs/","/css/","/loginServlet","register.html","/registerServlet","/checkCodeServlet","/js/"};
        String url=req.getRequestURL().toString();
        for(String allowedUrl:allowedUrls){
            if(url.contains(allowedUrl)){
                chain.doFilter(request, response);
                return;
            }
        }


        if(req.getSession().getAttribute("isLogin") == "true" )
        {
            chain.doFilter(request, response);
        }
        else{
            res.sendRedirect(req.getContextPath()+"/login.html");
        }

    }
}
