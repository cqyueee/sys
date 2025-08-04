package org.example.springboot.service;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Sideshow;
import org.example.springboot.exception.CustomException;
import org.example.springboot.mapper.SideshowMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SideshowService {

    @Resource
    private SideshowMapper sideshowMapper;

    public void add(Sideshow sideshow) {
        sideshowMapper.insert(sideshow);
    }

    public void update(Sideshow sideshow) {
        sideshowMapper.updateById(sideshow);
    }

    public void deleteById(Integer id) {
        sideshowMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for(Integer id : ids){
            this.deleteById(id);
        }
    }

    public Sideshow selectById(Integer id) {
        return sideshowMapper.selectById(id);
    }

    public List<Sideshow> selectAll(Sideshow sideshow) {
        List<Sideshow> list = sideshowMapper.selectAll(sideshow);
        return list;
    }
    public PageInfo<Sideshow> selectPage(Sideshow sideshow,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum,pageSize);
        List<Sideshow> list = sideshowMapper.selectAll(sideshow);
        return PageInfo.of(list);
    }
}