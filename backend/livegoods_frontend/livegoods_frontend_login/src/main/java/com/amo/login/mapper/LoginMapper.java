package com.amo.login.mapper;

import com.amo.pojo.LoginLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    /**
     * 向登录日志表新增数据
     * @param loginLog
     * @return
     */
    int insertLoginLog(LoginLog loginLog);
}
