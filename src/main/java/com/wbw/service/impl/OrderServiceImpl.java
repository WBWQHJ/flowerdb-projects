package com.wbw.service.impl;

import com.wbw.mapper.OrderMapper;
import com.wbw.pojo.Orders;
import com.wbw.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Override
    public void insert(Orders orders) {
    this.orderMapper.insert(orders);
    }

    @Override
    public List<Orders> Select(int uID) {
        return this.orderMapper.Select(uID);
    }


    //获取OID
    @Override
    public Orders getOID(int uID) {
        return this.orderMapper.getOID(uID);
    }

    @Override
    public List<Orders> AllOrder() {
        return this.orderMapper.AllOrder();
    }

    @Override
    public void OrderUpdateUser(int oID) {
        this.orderMapper.OrderUpdateUser(oID);
    }

    @Override
    public void OrderUpdate(int oID) {
        this.orderMapper.OrderUpdate(oID);
    }

    @Override
    public Orders getOrderById(int oID) {

        return this.orderMapper.getOrderById(oID);
    }
}
