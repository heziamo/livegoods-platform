package com.itbaizhan.banner.service.impl;

import com.itbaizhan.banner.mapper.BannerMapper;
import com.itbaizhan.banner.service.BannerService;
import com.itbaizhan.commons.redis.dao.RedisDao;
import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.pojo.Banner;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/*
@DubboService，会发布当前类所实现的接口。
不用考虑接口是否需要对外发布，整个项目所有的service接口都发布。
以后需要调用时，直接调用即可。
 */
@DubboService
public class BannerServiceImpl implements BannerService {
    @Autowired
    private BannerMapper bannerMapper;
    @Value("${livegoods.nginx.host}") // ${}里面必须和配置文件的key完全一致
    private String nginxHost;// 变量名是任意的
    // 之前对Spring Data Redis的上层封装
    @Autowired
    private RedisDao redisDao;
    @Value("${livegoods.redis.banner}")
    private String bannerKey;
    @Override
    public LivegoodsResult showBanner() {
        // 边路缓存思想：查询时应该先查询Redis，如果redis中没有这个缓存数据再查询mysql
        if(redisDao.hasKey(bannerKey)){// 如果成立，说明redis已经缓存过，直接返回缓存的信息就可以了
            System.out.println("banner走缓存");
            return redisDao.get(bannerKey);
        }
        // 从数据库中查询出来的所有轮播图信息
        List<Banner> list = bannerMapper.selectBannerVisible();
        // 放所有图片的信息
        List<String> imgs = new ArrayList<>();
        // 遍历，取出url，放入到imgs中
        list.forEach(banner -> {
            imgs.add(nginxHost+banner.getUrl());
        });
        LivegoodsResult lg = LivegoodsResult.ok(imgs);
        // 把数据缓存到redis中，缓存时间为7天
        redisDao.set(bannerKey,lg,7, TimeUnit.DAYS);
        return lg;
    }
}
