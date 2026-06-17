package com.wbw.config;

import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AlipayConfig {

    // 应用ID,您的APPID，收款账号既是您的APPID对应支付宝账号
    public static String APP_ID = "9021000161695345";

    // 商户私钥，您的PKCS8格式RSA2私钥
    public static String MERCHANT_PRIVATE_KEY = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCLAqNnlArsGkfMkub1GORbDaUlccvpIaFRWkuqeaxF+o8BdShLmp+GFkHzfTvFQ5Ugn3Jd5B5KiMWA+g1obFvTmRwG66HsI8nV4YLkxZk1G298LCwPEv3wLu5DhU0aCUzj6FH+y2pSP3BLMcrG77WcpCDtw8R10zNfWQhsEpY7WjGhkOWSbSZtgzEqa1YQap77HZFmEqKo+h3qgOE9ymTIwM7iu3GSLqQgKmDZ/bni5fT26p6sdDTn+WJaEoBss3CQEDpsIFuYtp1975namLroiHQIcRgl6os0rg7n1FCFaOs603Iwp9Nd4BFrAxl1OOkkoRrvdZoVMu4EDRXO+B4/AgMBAAECggEAXA0lM8O+79X/UaK9ufP/06PXhlIy23BfqMWIcZ0czUI8TJTOWDJODLbUeW6mk9xK9k1fqHkU7fpf/yaWll2a+SXcf2Ct2vdgAnfQ+7k12QsP6kQ98MV8zv3k3WV6RxF9jzYahgUhpNFJhSG1y8KUmuO8wnXutK9kx3DnuNkeDrKLiVa1zPZJlQEPFJ872VtCOIyIN2Jf9jwMDTl4OM/1AfRzqYZ6Ve78g2S6R+TI2ZDvpY+9p5pBjLD7lUDg/bYvDPDV3X/jx2vzuXJcZxoymoO9FIxseuOsvtXhNkfYjXKphoMrWqW4LaZxQxHyXjCW8oDrcMsrkt1gE3PP0o6DYQKBgQDybJEYXKflNlEtj/Zrn3SuJG9DORs3AjVpDeWeDFqjIX4/1laH4QxKSrwLIQ3dHUxYVxT6HJoR6ZBckH7YICeYtWlM6nLRITaUd0hRBv0nyMSxe2H5abiHD52rshSwxvYB53WmClX9TvgZWje8Bxkrzr1BWzziaWUXyO4Tsp+U1wKBgQCSy4OKabczTGRm4i9ym5RdJLH1Sqt4Y7KthBo1t+gVQ8XDnpRjUBPub7EBiqXizGibxaBeYXzDJJ6/gbO15fsyqrHcCzrJxBTDWhM2IVn+GiWc9iscMNzZpWuPfG9Aq3iLhsDgQRIZhYp6X/xaR4QYufisXyDBBstyuT1zZxIs2QKBgH0qGrv2UuVgZwdcNgGZIZgrzZpqqKd9J3BnMW+ptz5Us6doFeMwCbVt4qroVQ0d7GYMCBOeotmuus9f923FJEyPFaAVyFQ7jr+W2qqjLh/VY+Cy8IHi2Ng68tBMMKyY/Tk8dRzWZ1FS7XvBfddB3vgkVMiiv8uyWPSv1GQtLIGfAoGAJqa/c+px+mfa59wWci7U2dGXqeaHT6OwoE9wN0S9LxwxLljK6XtkRBvUl3tSQm1f/eQDXdZ9a0RxKCuWjgaIJcccHbw3NnkSnn1RIaeWcnmf/bwzjbCv9f7AW3+AK576loJctq9rfJzU4XP0ljDOb1RITdqeXTTUzNhJfeFdv8ECgYEA3HPnfrI7bC1F5YZLkk/OC4U5fdpKdb3/HJGZzZ15oV8yighNhV/q7iS1C+oPFhiuayRexNGYXihplvyeVi7y6blFxiz6ojcyeyx3pVJjo1LE+1WUKeOglnaW2FqxNy3Hrbc5SRCttmYUWUE3CiK1wH6M5ejHj3cetMTZJ4C+Q5M=";

    // 支付宝公钥,查看地址：https://openhome.alipay.com/platform/keyManage.htm 对应APPID下的支付宝公钥。
    public static String ALIPAY_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAgUmbFRVCPQWvD0JvqDW7AUprYbeArKfZXF1LcWDacP9DZ7Vil92n/+HtkMMJ70YzCq1AMHJKoZDC4tw9YBHceYtLZjnRob75s44Z0Zs/dq2ErZSgrVYBiMaChLndLDxvAc6xyCDSg18EfH248vivm/QAxldvxi+3NVofrD7X6Y2Rp8v8fPAJDpEyeUJ/gCpWpu4Hj0VeM4bJSLY27YiBEoWJNUBB1/FrzmmPyS+gRR5hMdCcHpZ3aaV4awclOqual1dy2gnJQZG2LuB4O1MUmqhxG6TgoELkDc2vVWUIHAowKkilClsjTyg2iPCPkTybu3Df/T0VjGgQ1wITrYk0EwIDAQAB";

    // 服务器异步通知页面路径  需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问: （  内网穿透）
    public static String notify_url =   "http://yijunwen.nat100.top/yijunwen_war_exploded/pay/notify";

    // 页面跳转同步通知页面路径 需http://格式的完整路径，不能加?id=123这类自定义参数，必须外网可以正常访问
    public static String return_url = "http://yijunwen.nat100.top/yijunwen_war_exploded/pay/return";

    // 签名方式
    public static String SIGN_TYPE = "RSA2";

    // 字符编码格式
    public static String CHARSET = "utf-8";

    // 支付宝网关
    public static String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";

    @Bean
    public AlipayClient alipayClient() {
        return new DefaultAlipayClient(GATEWAY_URL, APP_ID, MERCHANT_PRIVATE_KEY, "json", CHARSET, ALIPAY_PUBLIC_KEY, SIGN_TYPE);
    }
}