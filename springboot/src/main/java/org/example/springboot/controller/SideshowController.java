package org.example.springboot.controller;

import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Sideshow;
import org.example.springboot.service.SideshowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 鸟类分类信息表前端操作接口
 **/
@RestController
@RequestMapping("/sideshow")
public class SideshowController {
    @Resource
    private SideshowService sideshowService;

    /*
    新增数据
     */
    @PostMapping("/add")
    public Result add(@RequestBody Sideshow sideshow){
        sideshowService.add(sideshow);
        return Result.success();
    }
    /*
    更新数据
     */

    @PutMapping("/update")
    public Result update(@RequestBody Sideshow sideshow){
        sideshowService.update(sideshow);
        return Result.success();
    }

    /*
    删除单个数据
     */
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        sideshowService.deleteById(id);
        return Result.success();
    }

    /*
    批量删除数据
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        sideshowService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Sideshow sideshow = sideshowService.selectById(id);
        return Result.success(sideshow);
    }

    @GetMapping("/selectAll")
    public Result selectAll(Sideshow sideshow) {
        List<Sideshow> list = sideshowService.selectAll(sideshow);
        return Result.success(list);
    }
    /*
    分页查询数据
    pageNum当前页码
    pageSize每页的个数
     */

    @GetMapping("/selectPage")
    public Result selectPage(Sideshow sideshow,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Sideshow> pageInfo = sideshowService.selectPage(sideshow,pageNum, pageSize);
        return Result.success(pageInfo);
    }

}