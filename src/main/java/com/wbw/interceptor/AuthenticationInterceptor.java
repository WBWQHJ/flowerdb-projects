package com.wbw.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AuthenticationInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // 检查用户是否已登录
        Object user = request.getSession().getAttribute("user");
//        if (user == null) {
//            // 用户未登录，重定向到登录页面
//            String script = "<script>alert('弹窗内容');</script>";
//            response.getWriter().write(script);
//            response.sendRedirect(request.getContextPath() + "/sign-in");
//            return false;
//        }



        if (user == null) {
            // 向客户端发送弹窗脚本
            String script = "<script>alert('请先登录！');</script>";
            response.getWriter().write(script);
            // 跳转到登录页面
            response.sendRedirect(request.getContextPath() +"/sign-in");
            return false; // 返回false表示拦截该请求
        }



        // 根据需要进行判断和处理
        if (user == null) {
            // 设置响应头，告诉浏览器返回的是HTML类型
            response.setContentType("text/html;charset=UTF-8");
            // 向客户端发送状态码和弹窗脚本
            response.setStatus(HttpServletResponse.SC_OK);
            response.getWriter().println("<script>alert('请先登录！');window.location='request.getContextPath() +/sign-in';</script>");
            return false; // 返回false表示拦截该请求
        }

//        // 根据需要进行判断和处理
//        if (需要弹窗的条件) {
//            // 向客户端发送弹窗脚本
//            String script = "<script>alert('弹窗内容');</script>";
//            response.getWriter().write(script);
//            return false; // 返回false表示拦截该请求
//        }

        // 用户已登录，继续处理请求
        return true;
    }

    // 其他方法略...





}
