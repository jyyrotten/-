package com.springlearn.springbootlearn.utils;

import cn.hutool.core.date.DateUtil;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;

public class TokenUtils {
    /**
     * 生成token
     * @param data 载荷
     * @param sign 签名秘钥
     * @return token字符串
     */
    public static String createToken(String data, String sign){
        return JWT.create().withAudience(data)//将用户名保存到token里面,作为载荷,当前项目放的是userId
                .withExpiresAt(DateUtil.offsetDay(new Date(),1))//设计token过期时间为1天
                .sign(Algorithm.HMAC256(sign));//以password作为签名密钥,hmac256加密
    }
}
