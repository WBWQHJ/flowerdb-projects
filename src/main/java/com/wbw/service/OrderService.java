package com.wbw.service;

import com.wbw.pojo.Orders;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderService {
    public void insert(Orders orders);

    public List<Orders> Select(int uID);

    public Orders getOID(int uID);
    public List<Orders> AllOrder();
    public void OrderUpdateUser(int oID);
    public void OrderUpdate(int oID);

    Orders getOrderById(int oID);
}
