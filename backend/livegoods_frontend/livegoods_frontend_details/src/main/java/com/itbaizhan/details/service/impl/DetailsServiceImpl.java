package com.itbaizhan.details.service.impl;

import com.itbaizhan.commons.redis.dao.RedisDao;
import com.itbaizhan.commons.utils.JSONUtils;
import com.itbaizhan.commons.vo.DetailsInfoVo;
import com.itbaizhan.commons.vo.DetailsVo;
import com.itbaizhan.commons.vo.LivegoodsResult;
import com.itbaizhan.details.mapper.DetailsMapper;
import com.itbaizhan.details.service.DetailsService;
import com.itbaizhan.pojo.House;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.util.concurrent.TimeUnit;

@DubboService
public class DetailsServiceImpl implements DetailsService {
    @Autowired
    private DetailsMapper detailsMapper;
    @Value("${livegoods.nginx.host}")
    private String nginxHost;
    // Spring Data Redis的上层封装
    @Autowired
    private RedisDao redisDao;
    @Value("${livegoods.redis.details}")
    private String detailsKey;
    @Override
    public LivegoodsResult showHouseDetails(Long id) {
        // 在redis的key命名规范为：xxx:xxx:xxxx 不是小驼峰、大驼峰、包名的规范
        // 不同id值缓存到不同的键值对中。id=1和id=2的值是不一样的，绝对不能共用同一个key的缓存内容
        String key = detailsKey + ":" +id;
        if(redisDao.hasKey(key)){
            System.out.println("details-缓存");
            return redisDao.get(key);
        }
        System.out.println("details-mysql");
        House house = detailsMapper.selectById(id);
        DetailsVo detailsVo = new DetailsVo();
        detailsVo.setId(house.getId());
        detailsVo.setHouseType(house.getHouseType());
        detailsVo.setCity(house.getCity());
        detailsVo.setBuyTime(house.getBuyTime());
        detailsVo.setRentType(house.getRentType());
        detailsVo.setPrice(house.getPrice());
        detailsVo.setTitle(house.getTitle());
        detailsVo.setBuy(house.getBuy());
        // 把数据库查询出来使用逗号分隔的图片地址转换为String[]类型
        String[] imgs = house.getImgs().split(",");
        for(int i = 0 ;i<imgs.length;i++){
            imgs[i]=nginxHost + imgs[i];
        }
        detailsVo.setImgs(imgs);
        DetailsInfoVo detailsInfoVo = JSONUtils.json2object(house.getInfo(), DetailsInfoVo.class);
        detailsVo.setInfo(detailsInfoVo);
        LivegoodsResult lg = LivegoodsResult.ok(detailsVo);
        redisDao.set(key,lg,5, TimeUnit.DAYS);
        return LivegoodsResult.ok(detailsVo);
    }

    @Override
    public LivegoodsResult clearHouseCache(Long id) {
        String key =detailsKey+":"+id;
        redisDao.del(key);
        return LivegoodsResult.ok();
    }
}
