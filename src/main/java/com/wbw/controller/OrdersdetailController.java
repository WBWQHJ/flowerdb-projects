package com.wbw.controller;

import com.wbw.service.OrdersdetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class OrdersdetailController {
    @Autowired
    private OrdersdetailService ordersdetailService;

}
