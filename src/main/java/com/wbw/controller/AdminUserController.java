package com.wbw.controller;

import com.wbw.pojo.User;
import com.wbw.service.AdminService;
import com.wbw.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminUserController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private UserService userService;


    //用户查看是否删除
    @RequestMapping("User-modify")
    public String UserModify(HttpServletRequest request){
        List<User> user=  this.userService.AllUser();
        System.out.println(user);
        request.setAttribute("list",user);
        return "/admin/user";
    }

    @RequestMapping("searchUser")
    public String SearchUser(HttpServletRequest request){
     String key = request.getParameter("key");
        System.out.println("key+"+key);
        User user =new User();
        if (key.length()==11) {
            // key为纯数字，判断为手机号
            // 执行手机号查询逻辑
            System.out.println(1);
            user.setuPhone(key);
            List<User> users = this.userService.choose(user);
            request.setAttribute("list",users);
            System.out.println("users"+users);
            return "/admin/user";
        }
        else if(key.length()==3 || key.length()==2 || key.length()==4){
            // key不为纯数字，判断为用户名
            // 执行用户名查询逻辑
            System.out.println(2);
            user.setuName(key);
            List<User> users = this.userService.choose(user);
            request.setAttribute("list",users);
            System.out.println("users"+users);

            return "/admin/user";
        }else {
            //用户账号
            System.out.println(3);
            user.setuNumber(key);
            List<User> users = this.userService.choose(user);
            request.setAttribute("list",users);
            System.out.println("users"+users);
            return "/admin/user";
        }

    }


    //删除用户 前端写了跳转器，删除成功了会跳转首页
    @RequestMapping("userdelete")
    public String UserDelete(HttpServletRequest request){
        int id = Integer.parseInt(request.getParameter("id"));
        this.userService.UserDelete(id);


        List<User> user=  this.userService.AllUser();
        System.out.println(user);
        request.setAttribute("list",user);
        // 将删除成功的信息添加到模型
//        model.addAttribute("deleteMessage", "用户删除成功！");

        return "/admin/user";
    }
}
