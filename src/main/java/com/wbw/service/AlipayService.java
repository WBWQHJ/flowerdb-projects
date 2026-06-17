package com.wbw.service;

import com.alipay.api.AlipayApiException;
import javax.servlet.http.HttpServletRequest;

public interface AlipayService {
    // 生成支付表单
    String createPayForm(String outTradeNo, String totalAmount, String subject) throws AlipayApiException;

    // 验证异步通知签名
    boolean rsaCheckV1(HttpServletRequest request) throws AlipayApiException;
}