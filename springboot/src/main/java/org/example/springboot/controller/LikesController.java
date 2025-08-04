package org.example.springboot.controller;

import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Likes;
import org.example.springboot.service.LikesService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 喜欢表前端操作接口
 **/
@RestController
@RequestMapping("/likes")
public class LikesController {

    @Resource
    LikesService likesService;

    @PostMapping("/set")
    public Result set(@RequestBody Likes likes){
        likesService.set(likes);
        return Result.success();
    }

}