package com.wbw.mapper;

import com.wbw.pojo.Orders;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

public interface OrderMapper {

    public void insert(Orders orders);
    public List<Orders> Select(int uID);

    public Orders getOID(int uID);

    public List<Orders> AllOrder();

    public void OrderUpdate(int oID);
    public void OrderUpdateUser(int oID);
    Orders getOrderById(int oID);

}
