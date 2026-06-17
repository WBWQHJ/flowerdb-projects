package com.wbw.controller;

import com.wbw.pojo.FScar;
import com.wbw.pojo.Good;
import com.wbw.pojo.Scar;
import com.wbw.pojo.User;
import com.wbw.service.GoodListService;
import com.wbw.service.ScarService;
import com.wbw.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ScarController {
    @Autowired
    private ScarService  scarService;

//    @Autowired
//    private GoodListMapper goodListMapper;

    @Autowired
    private GoodListService goodListService;
    @Autowired
    private UserService userService;

    //添加商品至购物车
   @RequestMapping("account/cart/add")
    public String Insertadd(HttpServletRequest request,HttpServletResponse response ) throws IOException {
       //商品的Id，从Good表中取出对应数据。
       int id = Integer.parseInt(request.getParameter("id"));

       Good good1 = goodListService.GoodDetail(id);
       int num = 1;
       String numParam = request.getParameter("num");
       if (numParam != null && !numParam.isEmpty()) {
           num = Integer.parseInt(numParam);
       }
       System.out.println("goID：" + id + "，数量：" + num);

       // 3. 库存检查
       int stock = good1.getGdQuantity();
       if (stock < num) {
           response.setContentType("text/html; charset=UTF-8");
           response.getWriter().write("<script>alert('库存不足！当前库存仅剩" + stock + "件，无法添加" + num + "件。'); history.back();</script>");
           return null;
       }

       //插入购物车Scar的值
       User user = (User) request.getSession().getAttribute("user");

       if (user == null) {
           response.setContentType("text/html; charset=UTF-8");
           response.getWriter().write("<script>alert('请先登录!'); location.href='" + request.getContextPath() + "/sign-in';</script>");
           return null;
       }
       int uID = user.getuID();


       System.out.println("uID:" + uID);
       if (uID != 0) {
           int gdID = good1.getGdID();
           String gdName = good1.getGdName();
           String gdImage = good1.getGdImage();
           double gdPrice = good1.getGdPrice();

           System.out.println("gdID:" + gdID);

           FScar fscar = new FScar(uID, gdID, gdName, gdImage, gdPrice);
           this.scarService.InsertGood(fscar);
       }


//       取出购物车的数据
           List<Scar> scars = this.scarService.SelectScar(uID);

           request.setAttribute("list", scars);
       return "add";
   }

   //删除商品
    @RequestMapping("account/cart/delete")
    public String DeleteScar(HttpServletRequest request){
//       取出购物车的ID
        int scID = Integer.parseInt(request.getParameter("id"));
        this.scarService.deleteScar(scID);
//       取出购物车的数据
        User user = (User) request.getSession().getAttribute("user");
        int uID = user.getuID();
        List<Scar> scars = this.scarService.SelectScar(uID);
        request.setAttribute("list",scars);
        return "add";
    }

   //查看自己的购物车
    @RequestMapping("account/cart/list")
    public String ScarUser(HttpServletRequest request, HttpServletResponse response)throws IOException {
        User user = (User) request.getSession().getAttribute("user");


        if (user == null) {
            response.setContentType("text/html; charset=UTF-8");
            response.getWriter().write("<script>alert('请先登录!'); location.href='" + request.getContextPath() + "/sign-in';</script>");
            return null;
        }
        int uID = user.getuID();
        List<Scar> scars = this.scarService.SelectScar(uID);
        request.setAttribute("list",scars);
        return "list";
    }

    // 测试地址页面
    @RequestMapping("account/cart/toAddress")
    public String toAddress(HttpServletRequest request, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/sign-in";
        }

        String[] scidParams = request.getParameterValues("scid");
        if (scidParams == null || scidParams.length == 0) {
            return "redirect:/account/cart/list";
        }

        // 获取前端提交的数量（顺序与scid一致）
        String[] scNumParams = request.getParameterValues("scNum");
        List<Integer> scidList = new ArrayList<>();
        Map<Integer, Integer> scNumMap = new HashMap<>();  // key=scid, value=新数量
        for (int i = 0; i < scidParams.length; i++) {
            int scid = Integer.parseInt(scidParams[i]);
            scidList.add(scid);
            if (scNumParams != null && i < scNumParams.length) {
                scNumMap.put(scid, Integer.parseInt(scNumParams[i]));
            }
        }

        // 从数据库查询购物车项（包含商品名称、图片、原数量）
        List<Scar> selectedCarts = scarService.selectScarByIds(scidList, user.getuID());

        // 用前端提交的新数量覆盖查出来的数量（不保存到数据库）
        for (Scar cart : selectedCarts) {
            Integer newNum = scNumMap.get(cart.getScID());
            if (newNum != null) {
                cart.setScNum(newNum);
            }
        }

        model.addAttribute("list", selectedCarts);
        return "/account/cart/Address";
    }



    // 接收 AJAX 请求，更新购物车中指定商品的数量
    @RequestMapping("account/cart/updateNum")
    @ResponseBody
    public Map<String, Object> updateScNum(HttpServletRequest request, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User user = (User) session.getAttribute("user");


        String scIDStr = request.getParameter("scID");
        String scNumStr = request.getParameter("scNum");

        if (scIDStr == null || scNumStr == null) {
            result.put("status", "error");
            result.put("message", "参数缺失");
            return result;
        }

        try {
            int scID = Integer.parseInt(scIDStr);
            int scNum = Integer.parseInt(scNumStr);
            if (scNum <= 0) {
                result.put("status", "error");
                result.put("message", "数量必须大于0");
                return result;
            }

            Integer gdID = scarService.getGoodIdByScId(scID, user.getuID());
            if (gdID == null) {
                result.put("status", "error");
                result.put("message", "购物车记录不存在");
                return result;
            }

            // 2. 查询商品详情（包含库存和名称）
            Good good = goodListService.GoodDetail(gdID);
            if (good == null) {
                result.put("status", "error");
                result.put("message", "商品不存在");
                return result;
            }

            int stock = good.getGdQuantity();
            if (scNum > stock) {
                // 提示商品名称 + 当前库存
                result.put("status", "error");
                result.put("message", "《" + good.getGdName() + "》库存不足，当前仅剩 " + stock + " 件");
                return result;
            }


            scarService.updateScNum(scID, scNum, user.getuID());  // 传入用户ID
            result.put("status", "success");

        } catch (NumberFormatException e) {
            result.put("status", "error");
            result.put("message", "参数格式错误");
        }
        return result;
    }
}
