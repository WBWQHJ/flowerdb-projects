package com.wbw.unit;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Bcrypt 密码加密工具类 SSM专用
 */
public class BcryptUtil {

    /**
     * 加密明文密码
     * @param plainPwd 前端传的原始密码
     * @return 加密后的密文（存数据库）
     */
    public static String encrypt(String plainPwd){
        // 自动生成随机盐 + 加密
        return BCrypt.hashpw(plainPwd, BCrypt.gensalt());
    }

    /**
     * 校验密码
     * @param plainPwd 前端输入的明文
     * @param dbPwd 数据库存的加密密文
     * @return true 密码正确
     */
    public static boolean checkPwd(String plainPwd, String dbPwd){
        return BCrypt.checkpw(plainPwd, dbPwd);
    }
}