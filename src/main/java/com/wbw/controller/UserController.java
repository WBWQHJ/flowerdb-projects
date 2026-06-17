package com.wbw.controller;
import com.wbw.pojo.User;
import com.wbw.service.GoodTypeService;
import com.wbw.service.UserService;
import com.wbw.unit.BcryptUtil;
import com.wbw.unit.MD5Util;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.UnsupportedEncodingException;
import java.util.List;

@Controller
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private GoodTypeService goodTypeService;
    //假如用户登入设置一个全局id


    //跳转注册页面
    @RequestMapping("sign-up")
    public String ToSign(){
        return "sign-up";
    }


    // 注册成功
    @RequestMapping("signup")
    public String InsertSigntoIndex(User user, HttpServletRequest request) throws UnsupportedEncodingException {
        // 1. 解决前端radio性别乱码（保留你的原有逻辑）


        // 2. 校验账号是否已存在（原有逻辑）
        if(this.userService.loginNumber(user)!=null){
            request.setAttribute("msg","账号已存在！请输入其他账号！");
            return "forward:sign-up";
        }

        // ===================== Bcrypt 加密 核心代码 =====================
        // 获取用户输入的明文密码
        String rawPassword = user.getuPwd();
        // 使用 Bcrypt 加密（自动加盐，无需手动处理盐）
        String bcryptPassword = BcryptUtil.encrypt(rawPassword);
        // 将加密后的密文设置回 user 对象
        user.setuPwd(bcryptPassword);
        // =================================================================

        // 3. 插入加密后的用户数据（原有逻辑）
        this.userService.insertUser(user);
        System.out.println(user); // 打印可看到密码已变成 bcrypt 密文
        request.setAttribute("successMsg", "注册成功！");
        return "forward:sign-up";
    }
    //跳转主页
//    @RequestMapping("index")
//    public String geindex(HttpServletRequest request){
//    List<GoodTypeController> goodTypes= this.goodTypeService.SelectGoodType();
//      request.setAttribute("goodtype",goodTypes);
//        System.out.println(goodTypes);
//        return  "index";
//
//    }
//跳转登入
    @RequestMapping("sign-in")
    public String  Tosingin(HttpServletRequest request){

        return "sign-in";
    }



    // 登入跳转主页
    // 优化后：不报错 + 显示用户名 + 密码正确
    @RequestMapping("signin")
    public String login(User user, HttpServletRequest request){
        String uNumber = user.getuNumber();
        String inputPwd = user.getuPwd();

        // 查询用户
        User dbUser = userService.selectUserByUNumber(uNumber);
        System.out.println("查到的用户信息：" + dbUser);

        if(dbUser == null){
            request.setAttribute("error","该账号不存在，请先注册！");
            return "sign-in";
        }

        // 从数据库取出密码
        String dbPwd = dbUser.getuPwd();

        boolean pass = false;

        // ========== 重点：加异常捕获，防止 Invalid salt version 报错 ==========
        try {
            // 正常校验 BCrypt 密码
            pass = BCrypt.checkpw(inputPwd, dbPwd);
        } catch (IllegalArgumentException e) {
            // 一旦出现密码格式错误、乱码、非BCrypt格式，直接当作密码错误
            pass = false;
        }

        if(pass){
            // 登录成功

            request.getSession().setAttribute("user", dbUser);
            return "index";
        }else{
            // 密码错误（包括格式错误、盐值错误、明文错误，全部统一提示）
            request.setAttribute("error","密码输入错误，请重新输入！");
            return "sign-in";
        }
    }


    @RequestMapping("sign-out")
    public String SignOut(HttpServletRequest request){
        HttpSession session = request.getSession(false);
        if (session != null) {
            // 彻底销毁会话，清除登录状态
            session.invalidate();
        }
        // 重定向到首页
        return "redirect:/index";
    }

}
