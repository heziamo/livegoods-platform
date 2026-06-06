package com.itbaizhan.login.controller;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.login.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private LoginService loginService;

    /**
     * 发送验证码接口
     * @param phone
     * @return
     */
    @PostMapping("/sendyzm")
    public LivegoodsResult sendYzm(String phone){
        return loginService.sendYZM(phone);
    }

    /**
     * 登录接口
     * @param username
     * @param password
     * @return
     */
    @PostMapping("/login")
    public LivegoodsResult login(String username,String password){
        return loginService.login(username,password);
    }
}
