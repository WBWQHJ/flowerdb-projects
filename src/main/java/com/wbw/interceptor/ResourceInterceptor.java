package com.wbw.interceptor;

import com.wbw.pojo.User;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
public class ResourceInterceptor extends HandlerInterceptorAdapter {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler)throws  Exception{
        User user=(User)request.getSession().getAttribute("user");
        String uri = request.getRequestURI();
        if(user!=null){
            return true;
        }
        if(uri.indexOf("sign-in")>=0){
            return true;
        }
        request.setAttribute("msg","您还没登入请登入！");
        response.sendRedirect(request.getContextPath() + "/sign-in");
        return false;
    }
}

