package com.itbaizhan.login.service.impl;

import com.itbaizhan.commons.redis.dao.RedisDao;
import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.login.service.LoginService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@DubboService
public class LoginServiceImpl implements LoginService {
    @Autowired
    private RedisDao redisDao;
    @Value("${livegoods.redis.yzm}")
    private String yzmKey;
    @Override
    public LivegoodsResult sendYZM(String phone) {
        // 拼接手机号，不同手机号，要有不同的验证码
        String key = yzmKey+phone;
        // 如果已经发过验证码，不允许重复发送
        if(redisDao.hasKey(key)){
            return LivegoodsResult.error("验证码有效期为2分钟，请不要重复发送");
        }
        // 如果没有发送过验证码，生成四位伪验证码，放入到Redis中，存储时间为2分钟
        StringBuilder sf = new StringBuilder();
        Random random = new Random();
        for(int i=0;i<4;i++){
            // nextInt(N) 产生一个大于等于0小于N的随机整数。
            sf.append(random.nextInt(10));
        }
        String validateCode = sf.toString();
        System.out.println(validateCode);
        redisDao.set(key,validateCode,2, TimeUnit.MINUTES);
        return LivegoodsResult.ok();
    }

    @Override
    public LivegoodsResult login(String username, String password) {
        /*
        1. 从redis中取出手机号的验证码，如果没有验证码说明登录失败
        2. 如果有验证码，判断验证码是否正确
        3. 如果正确，删除掉redis中的验证码
         */
        String key = yzmKey+username;
        if(redisDao.hasKey(key)){
            String validateCode = redisDao.get(key).toString();
            if(validateCode.equals(password)){// 验证码正确
                redisDao.del(key);
                return LivegoodsResult.ok();
            }
        }
        return LivegoodsResult.error("用户名或密码错误");
    }
}
