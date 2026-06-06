package com.itbaizhan.seckill.controller;

import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.seckill.service.SeckillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 秒杀服务接口
 */
@RestController
public class SeckillController {
    @Autowired
    private SeckillService seckillService;

    /**
     * 获取到预订时间
     * @param id 主键
     * @return 视图数据
     */
    @GetMapping("/buytime")
    public LivegoodsResult buytime(Long id){
        return seckillService.buytime(id);
    }

    /**
     * 预订接口
     * @param id
     * @param user
     * @return
     */
    @RequestMapping("/buyaction")
    public LivegoodsResult buyaction(Long id,String user){
        return  seckillService.buyaction(id,user);
    }
}
