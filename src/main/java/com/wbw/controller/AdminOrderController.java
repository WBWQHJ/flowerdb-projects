package com.wbw.controller;

import com.wbw.pojo.Orders;
import com.wbw.service.AdminService;
import com.wbw.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Controller
public class AdminOrderController {
    @Autowired
    private AdminService adminService;

    @Autowired
    private OrderService orderService;

    //    修改订单
    @RequestMapping("/admin/order/list")
    public String addUser(HttpServletRequest request){

        List<Orders> orders = this.orderService.AllOrder();
        request.setAttribute("order",orders);
        return "/admin/order";
    }


    @RequestMapping("/admin/order/deliver")
    public String deliver(HttpServletRequest request){
        int oID = Integer.parseInt(request.getParameter("id"));
        System.out.println("oID"+oID);
     this.orderService.OrderUpdate(oID);
        return "forward:list";
    }
}
