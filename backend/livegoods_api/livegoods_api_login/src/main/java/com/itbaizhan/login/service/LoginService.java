package com.itbaizhan.login.service;


import com.itbaizhan.commons.vo.LivegoodsResult;

public interface LoginService {
    /**
     * 发送验证码
     * @param phone 手机号
     * @return 发送结果
     */
    LivegoodsResult sendYZM(String phone);

    LivegoodsResult login(String username,String password);
}
