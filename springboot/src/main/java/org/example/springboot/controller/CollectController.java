package org.example.springboot.controller;

import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Collect;
import org.example.springboot.service.CollectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏表前端操作接口
 **/
@RestController
@RequestMapping("/collect")
public class CollectController {

    @Resource
    CollectService collectService;

    @PostMapping("/set")
    public Result set(@RequestBody Collect collect){
        collectService.set(collect);
        return Result.success();
    }

}