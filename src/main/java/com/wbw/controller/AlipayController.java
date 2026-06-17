package com.wbw.controller;

import com.alipay.api.AlipayApiException;
import com.wbw.pojo.Orders;
import com.wbw.pojo.User;
import com.wbw.service.AlipayService;
import com.wbw.service.OrderService;
import com.wbw.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
@RequestMapping("/pay")
public class AlipayController {

    @Autowired
    private AlipayService alipayService; // 这里注入的是接口
    @Autowired
    private OrderService orderService;
    @Autowired
    private UserService userService;
    // 发起支付请求
    @RequestMapping("/goPay")
    public void goPay(String outTradeNo, String totalAmount, String subject, HttpServletResponse response) throws IOException, AlipayApiException {
        String form = alipayService.createPayForm(outTradeNo, totalAmount, subject);
        response.setContentType("text/html;charset=utf-8");
        response.getWriter().write(form);
        response.getWriter().flush();
        response.getWriter().close();
    }

    // 支付宝异步通知
    @PostMapping("/notify")
    @ResponseBody
    public String notifyUrl(HttpServletRequest request) throws AlipayApiException {
        if (alipayService.rsaCheckV1(request)) {
            String tradeStatus = request.getParameter("trade_status");
            String outTradeNo = request.getParameter("out_trade_no");
            String tradeNo = request.getParameter("trade_no");
            if (tradeStatus.equals("TRADE_SUCCESS")) {
                // 在这里调用你的 OrderService 更新订单状态
                // orderService.updateOrderStatus(outTradeNo, "已支付");
                return "success";
            }
            return "fail";
        } else {
            return "fail";
        }
    }

    // 支付成功后，跳回你的【订单列表页】
    @GetMapping("/return")
    public String returnUrl(HttpServletRequest request) throws AlipayApiException {
        if (alipayService.rsaCheckV1(request)) {
            // 直接跳转到你的订单页面！
            String outTradeNo = request.getParameter("out_trade_no"); // 订单号
            System.out.println("订单号"+outTradeNo);
            // 根据订单号查询订单
            Orders orders = orderService.getOrderById(Integer.parseInt(outTradeNo));
            if (orders != null) {
                int uID = orders.getuID();
                // 查询用户
                User user = userService.getUser(uID);
                if (user != null) {
                    request.getSession().setAttribute("user", user);
                }
            }
              return "redirect:/account/order/orders";
        } else {
            return "error";
        }
    }
}