package com.wbw.controller;

import com.wbw.pojo.Admin;
import com.wbw.pojo.User;
import com.wbw.service.AdminService;
import com.wbw.service.UserService;
import com.wbw.unit.BcryptUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.rmi.server.UID;
import java.util.List;

@Controller
public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private UserService userService;
//登入页面
    @RequestMapping("adlogin")
    public  String login(){

        return "adlogin";
    }


//登入跳主页
    @RequestMapping("adlogins")
    public  String loginToindex(Admin admin, HttpServletRequest request){

      Admin admin1= this.adminService.login(admin);
      if(admin1!=null){
          List<User> user = this.userService.AllUser();
          //传user
          request.setAttribute("user",user);
          //传管理员信息
          request.getSession().setAttribute("admin1",admin1);
          return "admin/index" ;
      }
        request.setAttribute("msg","用户名或密码错误！");
        return "adlogin";
    }

    @RequestMapping("adlogin-out")
    public String adminout(HttpServletRequest request){
        try{
            // 获取当前请求的 HttpSession 对象
            HttpSession session = request.getSession();
            // 清除会话中的所有属性
//        session.invalidate();
            session.removeAttribute("admin1");
            return "redirect:adlogin";
        }catch (Exception e){
            e.printStackTrace();
            request.setAttribute("msg","系统错误！");
            return "redirect:adlogin";
        }
    }


    //假如需要跳转首页控制器，需要加载的数据
    @RequestMapping("adminIndex")
    public String adminIndex(HttpServletRequest request){
        List<User> user=  this.userService.AllUser();
        System.out.println(user);
        request.setAttribute("user",user);
        return "admin/index";
    }







    //跳转新增用户页面
    @RequestMapping("New-User")
    public String NewUser(){

        return  "/admin/New-User";
    }


    //新增用户跳转首页
    @RequestMapping("UserNews")
    public String UserNews(User user, HttpServletRequest request) throws UnsupportedEncodingException {
//        System.out.println("Sex:"+request.getParameter("uSex"));
        //解决从前端页面radio读取 到数据库  数据乱码的问题
//          String uSex = new String(request.getParameter("uSex").getBytes("ISO-8859-1"), "UTF-8");
          user.setuSex(user.getuSex());
        System.out.println("uBirth"+request.getParameter("uBirth"));


        if(this.userService.loginNumber(user)!=null){
            request.setAttribute("msg","账号已存在！");
            return "/admin/New-User";
        }
        this.userService.insertUser(user);

        return "forward:adminIndex";
    }

    // 编辑用户（路径参数写法，不再暴露 ?id=1）
    @RequestMapping("user-edit")
    public String useredit(Integer id,
            HttpServletRequest request){
        // 直接拿到路径里的用户ID，不用再 getParameter 啦
        User user = this.userService.getUser(id);
        request.setAttribute("user", user);
        return "/admin/user-edit";
    }

    @RequestMapping("edit-user")
    public String UserEdit(User user,HttpServletRequest request){
        int uID = Integer.parseInt(request.getParameter("uid"));


        user.setuID(uID);

        // ===================== 加密开始 =====================
        // 获取用户提交的明文密码
        String rawPassword = user.getuPwd();

        // 判断密码不为空才加密（避免空密码被加密）
        if (rawPassword != null && !rawPassword.trim().isEmpty()) {
            // 使用 BCrypt 加密
            String encryptedPassword = BcryptUtil.encrypt(rawPassword);
            // 把加密后的密码设置回 user 对象
            user.setuPwd(encryptedPassword);
        }
        // ===================== 加密结束 =====================


        this.userService.UPDATEUSER(user);
        return "forward:adminIndex";
    }


}
