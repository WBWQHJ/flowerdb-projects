package com.wbw.service.impl;

import com.wbw.mapper.OrdersdetailMapper;
import com.wbw.pojo.Ordersdetail;
import com.wbw.service.OrdersdetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrdersdetailServiceImpl implements OrdersdetailService {
    @Autowired
    private OrdersdetailMapper ordersdetailMapper;

    @Override
    public void insertOD(Ordersdetail ordersdetail) {
        this.ordersdetailMapper.insertOD(ordersdetail);
    }
}
