package org.example.springboot.service;


import cn.hutool.core.collection.CollUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Collect;
import org.example.springboot.mapper.CollectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectService {

    @Resource
    CollectMapper collectMapper;

    /*
    1收藏2取消收藏
     */
    public void set(Collect collect) {
         List<Collect> collectList = collectMapper.selectCollect(collect);
        if(CollUtil.isNotEmpty(collectList)){
            collectMapper.delete(collect);
        } else {
            collectMapper.insert(collect);
        };
    }

    public List<Collect> selectCollect(Integer fid,Integer userId,String module){
        Collect collect = new Collect();
        collect.setFid(fid);
        collect.setUserId(userId);
        collect.setModule(module);
        return   collectMapper.selectCollect(collect);
    }



}