package org.example.springboot.controller;

import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Birds;
import org.example.springboot.entity.Notebook;
import org.example.springboot.service.BirdsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 鸟类信息表前端操作接口
 **/
@RestController
@RequestMapping("/birds")
public class BirdsController {
    @Resource
    private BirdsService birdsService;

    /*
    新增数据
     */
    @PostMapping("/add")
    public Result add(@RequestBody Birds birds){
        birdsService.add(birds);
        return Result.success();
    }
    /*
    更新数据
     */

    @PutMapping("/update")
    public Result update(@RequestBody Birds birds){
        birdsService.update(birds);
        return Result.success();
    }

    @PutMapping("/updateCount/{id}")
    public Result updateCount(@PathVariable Integer id){
        birdsService.updateCount(id);
        return Result.success();
    }

    /*
    删除单个数据
     */
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        birdsService.deleteById(id);
        return Result.success();
    }

    /*
    批量删除数据
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        birdsService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Birds birds = birdsService.selectById(id);
        return Result.success(birds);
    }

    @GetMapping("/selectById/{id}/{userId}")
    public Result selectById(@PathVariable Integer id,@PathVariable Integer userId) {
        Birds birds = birdsService.selectById(id,userId);
        return Result.success(birds);
    }

    @GetMapping("/selectAll")
    public Result selectAll(Birds birds) {
        List<Birds> list = birdsService.selectAll(birds);
        return Result.success(list);
    }

    @GetMapping("/selectCollect")
    public Result selectCollect(Birds birds) {
        List<Birds> list = birdsService.selectCollect(birds);
        return Result.success(list);
    }

    //首页推荐

    /*
    分页查询数据
    pageNum当前页码
    pageSize每页的个数
     */

    @GetMapping("/selectPage")
    public Result selectPage(Birds birds,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Birds> pageInfo = birdsService.selectPage(birds,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/selectAllBirds")
    public Result selectAllBirds(Birds birds,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "6") Integer pageSize){
        PageInfo<Birds> pageInfo = birdsService.selectAllBirds(birds,pageNum, pageSize);
        return Result.success(pageInfo);
    }


}