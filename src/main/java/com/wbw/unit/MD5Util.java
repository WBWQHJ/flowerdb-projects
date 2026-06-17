package com.wbw.unit;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * MD5加密工具类
 */
public class MD5Util {
    /**
     * 对字符串进行MD5加密（返回32位小写密文）
     * @param str 明文
     * @return 密文
     */
    public static String encrypt(String str) {
        try {
            // 获取MD5加密实例
            MessageDigest md = MessageDigest.getInstance("MD5");
            // 加密字符串（转字节数组）
            byte[] digest = md.digest(str.getBytes());
            // 将字节数组转为16进制字符串（MD5标准格式）
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                // 转2位16进制，不足补0
                String hex = Integer.toHexString(b & 0xFF);
                if (hex.length() == 1) {
                    sb.append("0");
                }
                sb.append(hex);
            }
            return sb.toString(); // 返回32位MD5密文
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            // 加密失败兜底，返回原明文（实际开发可抛异常）
            return str;
        }
    }
}