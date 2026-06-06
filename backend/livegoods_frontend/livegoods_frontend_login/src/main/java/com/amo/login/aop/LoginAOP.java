package com.amo.login.aop;

import com.amo.commons.vo.LivegoodsResult;
import com.amo.login.mapper.LoginMapper;
import com.amo.pojo.LoginLog;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Aspect // 当前类是切面类，在类中定义通知方法
public class LoginAOP {
    @Autowired
    private LoginMapper loginMapper;

    @AfterReturning(pointcut = "execution(* com.amo.login.service.impl.LoginServiceImpl.login(String,String)) " +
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
