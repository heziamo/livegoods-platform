package com.itbaizhan.login.mapper;

import com.itbaizhan.pojo.LoginLog;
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
