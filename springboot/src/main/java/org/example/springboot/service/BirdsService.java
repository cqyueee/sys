package org.example.springboot.service;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.el.parser.Token;
import org.example.springboot.common.ModuleEnum;
import org.example.springboot.common.RoleEnum;
import org.example.springboot.entity.*;
import org.example.springboot.exception.CustomException;
import org.example.springboot.mapper.BirdsMapper;
import org.springframework.stereotype.Service;
import org.example.springboot.utils.TokenUtils;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BirdsService {

    @Resource
    private BirdsMapper birdsMapper;
    @Resource
    CollectService collectService;

    public void add(Birds birds) {
        birds.setTime(DateUtil.now());
        Integer count = birds.getCount(); //账号
        if (count == null) {
            birds.setCount(0);
        }
        birdsMapper.insert(birds);
    }

    public void update(Birds birds) {
        birdsMapper.updateById(birds);
    }

    public void deleteById(Integer id) {
        birdsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for(Integer id : ids){
            this.deleteById(id);
        }
    }

    public Birds selectById(Integer id) {
        Birds birds = birdsMapper.selectById(id);
        Account currentUser = TokenUtils.getCurrentUser();
        Integer userId = null;
        if(RoleEnum.USER.name().equals(currentUser.getRole())){
            userId = currentUser.getId();
        }
        List<Collect> collectList = collectService.selectCollect(id, userId, ModuleEnum.BIRDS.getValue());
        birds.setUserCollect(CollUtil.isNotEmpty(collectList));

        List<Collect> list = collectService.selectCollect(id,null,ModuleEnum.BIRDS.getValue());
        birds.setCollectCount(list.size());

        return birds;
    }

    public Birds selectById(Integer id,Integer userId) {
        Birds birds = birdsMapper.selectById(id);
        List<Collect> collectList = collectService.selectCollect(id, userId, ModuleEnum.BIRDS.getValue());
        birds.setUserCollect(CollUtil.isNotEmpty(collectList));

        List<Collect> list = collectService.selectCollect(id,null,ModuleEnum.BIRDS.getValue());
        birds.setCollectCount(list.size());

        return birds;
    }

    public List<Birds> selectAll(Birds birds) {
        return birdsMapper.selectAll(birds);
    }

    public PageInfo<Birds> selectPage(Birds birds,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Birds> list = birdsMapper.selectAll(birds);
        return PageInfo.of(list);
    }

    public void updateCount(Integer id) {
        birdsMapper.updateCount(id);
    }

    public List<Birds> selectCollect(Birds birds) {
        //普通用户只查询自己的
//        Account currentUser = TokenUtils.getCurrentUser();
//        if(RoleEnum.USER.name().equals(currentUser.getRole())){
//            birds.setUserId(currentUser.getId());
//        }
        return birdsMapper.selectCollect(birds);
    }

    //首页推荐
    public PageInfo<Birds> selectAllBirds(Birds birds, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, 6);
        List<Birds> list = getRandomEightBirds(birds);
        return PageInfo.of(list);
    }

    public List<Birds> getRandomBirds(List<Birds> allBirds, int count) {
        if (allBirds == null || allBirds.size() <= count) {
            return allBirds;
        }
        // 创建列表副本以避免修改原始列表
        List<Birds> shuffled = new ArrayList<>(allBirds);
        // 随机打乱顺序
        Collections.shuffle(shuffled);
        // 返回前count条
        return shuffled.subList(0, count);
    }

    public List<Birds> getRandomEightBirds(Birds birds) {
        // 1. 查询所有符合条件的笔记
        List<Birds> allBirds = birdsMapper.selectAllBirds(birds);

        // 2. 随机选取8条
        return getRandomBirds(allBirds, 4);
    }
}