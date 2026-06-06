package com.itbaizhan.login.aop;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.login.mapper.LoginMapper;
import com.itbaizhan.pojo.LoginLog;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Aspect // 当前类是切面类，在类中定义通知方法
public class LoginAOP {
    @Autowired
    private LoginMapper loginMapper;

    @AfterReturning(pointcut = "execution(* com.itbaizhan.login.service.impl.LoginServiceImpl.login(String,String)) " +
            "&& args(username,password)",returning = "lg")
    public void loginLog(String username, String password, LivegoodsResult lg){
        LoginLog loginLog = new LoginLog();
        loginLog.setPhone(username);
        loginLog.setLoginType("验证码");
        if(lg.getStatus()==200){
            loginLog.setLoginResult("成功");
        }else{
            loginLog.setLoginResult("失败");
        }
        loginMapper.insertLoginLog(loginLog);
    }
}
