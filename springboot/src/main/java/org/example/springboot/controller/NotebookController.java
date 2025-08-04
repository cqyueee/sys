package org.example.springboot.controller;

import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.common.Result;
import org.example.springboot.entity.Birds;
import org.example.springboot.entity.Notebook;
import org.example.springboot.service.NotebookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 鸟类笔记前端操作接口
 **/
@RestController
@RequestMapping("/notebook")
public class NotebookController {
    @Resource
    private NotebookService notebookService;

    /*
    新增数据
     */
    @PostMapping("/add")
    public Result add(@RequestBody Notebook notebook){
        notebookService.add(notebook);
        return Result.success();
    }
    /*
    更新数据
     */

    @PutMapping("/update")
    public Result update(@RequestBody Notebook notebook){
        notebookService.update(notebook);
        return Result.success();
    }

    @PutMapping("/updateCount/{id}")
    public Result updateCount(@PathVariable Integer id){
        notebookService.updateCount(id);
        return Result.success();
    }

    /*
    删除单个数据
     */
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        notebookService.deleteById(id);
        return Result.success();
    }

    /*
    批量删除数据
     */
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        notebookService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Notebook notebook = notebookService.selectById(id);
        return Result.success(notebook);
    }

    @GetMapping("/selectById/{id}/{viewId}")
    public Result selectById(@PathVariable Integer id,@PathVariable Integer viewId) {
        Notebook notebook = notebookService.selectById(id,viewId);
        return Result.success(notebook);
    }

    @GetMapping("/selectAll")
    public Result selectAll(Notebook notebook) {
        List<Notebook> list = notebookService.selectAll(notebook);
        return Result.success(list);
    }

    @GetMapping("/selectCollect")
    public Result selectCollect(Notebook notebook) {
        List<Notebook> list = notebookService.selectCollect(notebook);
        return Result.success(list);
    }
    /*
    分页查询数据
    pageNum当前页码
    pageSize每页的个数
     */

    @GetMapping("/selectPage")
    public Result selectPage(Notebook notebook,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Notebook> pageInfo = notebookService.selectPage(notebook,pageNum, pageSize);
        return Result.success(pageInfo);
    }


    @GetMapping("/selectAllNotebook")
    public Result selectAllNotebook(Notebook notebook,
                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                    @RequestParam(defaultValue = "10") Integer pageSize){
        PageInfo<Notebook> pageInfo = notebookService.selectAllNotebook(notebook,pageNum, pageSize);
        return Result.success(pageInfo);
    }

}