<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>支付宝支付测试</title>
</head>
<body>
<h2>SSM商城支付宝支付测试</h2>
<!-- 表单直接调用你的支付接口 /pay/goPay -->
<form action="/yijunwen_war_exploded/pay/goPay" method="post">
    订单号：<input type="text" name="outTradeNo" value="ORDER20260305001" readonly><br><br>
    支付金额：<input type="text" name="totalAmount" value="88.88" readonly><br><br>
    商品名称：<input type="text" name="subject" value="SSM商城测试商品" readonly><br><br>
    <button type="submit" style="padding: 10px 30px; font-size: 16px;">立即支付</button>
</form>
</body>
</html>