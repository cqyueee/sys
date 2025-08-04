package org.example.springboot.service;


import cn.hutool.core.collection.CollUtil;
import jakarta.annotation.Resource;
import org.example.springboot.entity.Likes;
import org.example.springboot.mapper.LikesMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LikesService {

    @Resource
    LikesMapper likesMapper;

    /*
    1收藏2取消收藏
     */
    public void set(Likes likes) {
         List<Likes> likesList = likesMapper.selectLikes(likes);
        if(CollUtil.isNotEmpty(likesList)){
            likesMapper.delete(likes);
        } else {
            likesMapper.insert(likes);
        };
    }

    public List<Likes> selectLikes(Integer fid,Integer userId){
        Likes likes = new Likes();
        likes.setFid(fid);
        likes.setUserId(userId);
        return   likesMapper.selectLikes(likes);
    }



}