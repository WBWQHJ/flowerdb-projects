package com.wbw.controller;

import com.wbw.pojo.*;
import com.wbw.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

@Controller
public class OrderController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private OrdersdetailService ordersdetailService;

    @Autowired
    private GoodListService goodListService;
    @Autowired
    private ScarService scarService;
    @Autowired
    private UserAddressService userAddressService;

//
//    // 购物车【结算按钮】触发的方法 → 生成订单 → 跳支付宝支付！
//    // 购物车【结算按钮】触发的方法 → 生成订单 → 跳支付宝支付！
//    @RequestMapping("account/order/order")
//    public String Order(@RequestParam("gdID")int[] gdIDs,
//                        @RequestParam("scNum")int[] scNums,
//                        HttpServletRequest request){
//
//        // 1. 获取总金额
//        double oTotal = Double.parseDouble(request.getParameter("oTotal"));
//        // 2. 获取当前用户ID
//        User user = (User) request.getSession().getAttribute("user");
//        int uID = user.getuID();
//
//        // 3. 插入订单到数据库
//        Orders orders2= new Orders();
//        orders2.setuID(uID);
//        orders2.setoTotal(oTotal);
//        this.orderService.insert(orders2);
//
//        // 4. 获取刚生成的订单ID（作为支付宝订单号）
//        Orders orders1 = this.orderService.getOID(uID);
//        int oID = orders1.getoID(); // 这个就是唯一订单号！
//
//        // 5. 插入订单详情 + 【新增：删除购物车商品】
//        Ordersdetail ordersdetail = new Ordersdetail();
//        for(int i=0;i<gdIDs.length;i++){
//            ordersdetail.setoID(oID);
//            ordersdetail.setGdID(gdIDs[i]);
//            ordersdetail.setGdNum(scNums[i]);
//            this.goodListService.updateQuantityAndSaleQty(gdIDs[i],scNums[i]);
//            this.ordersdetailService.insertOD(ordersdetail);
//
//            // ====================== 新增核心：移除购物车商品 ======================
//            // 根据用户ID + 当前商品ID，删除购物车中对应的记录
//            this.scarService.deleteCartByUserAndGoods(uID, gdIDs[i]);
//            // ====================================================================
//        }
//
//        // 6. 跳支付宝支付
//        return "redirect:/pay/goPay?outTradeNo="+ oID +"&totalAmount="+ oTotal +"&subject=Order";
//    }



    // 购物车【结算按钮】触发的方法 → 生成订单 → 跳支付宝支付！
    @RequestMapping("account/order/order")
    @Transactional(rollbackFor = Exception.class)
    public String Order(UserAddress address,        // 直接用 UserAddress 接收地址参数
                        @RequestParam("gdID") int[] gdIDs,
                        @RequestParam("scNum") int[] scNums,
                        HttpServletRequest request) {

        // 1. 获取总金额
        double oTotal = Double.parseDouble(request.getParameter("oTotal"));
        // 2. 获取当前用户ID
        User user = (User) request.getSession().getAttribute("user");
        int uID = user.getuID();

        // 3. 完善地址对象（设置用户ID、默认标志、时间等，这些前端没传）
        address.setUserId(uID);
        address.setIsDefault(0);            // 非默认地址
        address.setCreateTime(new Date());
        address.setUpdateTime(new Date());
        // 插入地址，插入后 address.getId() 会自动回填
        userAddressService.insertAddress(address);

        // 4. 创建订单
        Orders orders = new Orders();
        orders.setuID(uID);
        orders.setoTotal(oTotal);
        orders.setAddressId(address.getId());   // 关联地址ID
        orders.setoStatus(1);                   // 待支付
        // 如果需要订单号，可以在应用层生成并 setoCode()
        orderService.insert(orders);            // 前提：OrderMapper.xml 配置了 useGeneratedKeys 且 SQL 包含 address_id
        int oID = orders.getoID();

        // 5. 订单详情、扣库存、删购物车
        for (int i = 0; i < gdIDs.length; i++) {
            Ordersdetail detail = new Ordersdetail();
            detail.setoID(oID);
            detail.setGdID(gdIDs[i]);
            detail.setGdNum(scNums[i]);

            // 扣减库存（内部抛异常则事务回滚）
            goodListService.updateQuantityAndSaleQty(gdIDs[i], scNums[i]);

            ordersdetailService.insertOD(detail);
            scarService.deleteCartByUserAndGoods(uID, gdIDs[i]);
        }

        // 6. 跳转支付宝
        return "redirect:/pay/goPay?outTradeNo=" + oID + "&totalAmount=" + oTotal + "&subject=Order";
    }


    @RequestMapping("/account/order/orders")
    public String Oreders(HttpServletRequest request){

        User user = (User) request.getSession().getAttribute("user");
        int uID = user.getuID();
       List<Orders> Orders = this.orderService.Select(uID);
       request.setAttribute("list",Orders);
        return "order";
    }

    @RequestMapping("/account/order/receipt")
    public String receipt(HttpServletRequest request){
    int oID = Integer.parseInt(request.getParameter("id"));
    this.orderService.OrderUpdateUser(oID);

    return "forward:orders";
    }


}
