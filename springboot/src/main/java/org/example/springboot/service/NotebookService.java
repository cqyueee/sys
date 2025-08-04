package org.example.springboot.service;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.example.springboot.common.ModuleEnum;
import org.example.springboot.common.RoleEnum;
import org.example.springboot.entity.*;
import org.example.springboot.mapper.NotebookMapper;
import org.example.springboot.utils.TokenUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class NotebookService {

    @Resource
    private NotebookMapper notebookMapper;
    @Resource
    private CollectService collectService;
    @Resource
    private LikesService likesService;

    public void add(Notebook notebook) {
        notebook.setDate(DateUtil.now());
        Integer count = notebook.getCount(); //账号
        String status = notebook.getStatus();
        if (status == null ){
            notebook.setStatus("待审核");
        }
        if (count == null) {
            notebook.setCount(0);
        }
        notebookMapper.insert(notebook);
    }

    public void update(Notebook notebook) {
        notebookMapper.updateById(notebook);
    }

    public void deleteById(Integer id) {
        notebookMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }


    public Notebook selectById(Integer id, Integer viewId) {
        Notebook notebook = notebookMapper.selectById(id);
        List<Collect> collectList = collectService.selectCollect(id, viewId, ModuleEnum.NOTEBOOK.getValue());
        notebook.setUserCollect(CollUtil.isNotEmpty(collectList));
        List<Collect> list = collectService.selectCollect(id, null, ModuleEnum.NOTEBOOK.getValue());
        notebook.setCollectCount(list.size());

        List<Likes> likesList = likesService.selectLikes(id, viewId);
        notebook.setUserLike(CollUtil.isNotEmpty(likesList));
        List<Likes> alllikesList = likesService.selectLikes(id, null);
        notebook.setLikesCount(alllikesList.size());


        return notebook;
    }

    public Notebook selectById(Integer id) {

        Notebook notebook = notebookMapper.selectById(id);
        Account currentUser = TokenUtils.getCurrentUser();
        Integer userId = null;
        if (RoleEnum.USER.name().equals(currentUser.getRole())) {
            userId = currentUser.getId();
        }
        List<Collect> collectList = collectService.selectCollect(id, userId, ModuleEnum.NOTEBOOK.getValue());
        notebook.setUserCollect(CollUtil.isNotEmpty(collectList));

        List<Collect> list = collectService.selectCollect(id, null, ModuleEnum.NOTEBOOK.getValue());
        notebook.setCollectCount(list.size());

        return notebook;
    }


    public List<Notebook> selectAll(Notebook notebook) {
        return notebookMapper.selectAll(notebook);
    }

    public PageInfo<Notebook> selectPage(Notebook notebook, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Notebook> list = notebookMapper.selectAll(notebook);
        return PageInfo.of(list);
    }

    public void updateCount(Integer id) {
        notebookMapper.updateCount(id);
    }

    public List<Notebook> selectCollect(Notebook notebook) {
        //普通用户只查询自己的
//        Account currentUser = TokenUtils.getCurrentUser();
//        if(RoleEnum.USER.name().equals(currentUser.getRole())){
//            birds.setUserId(currentUser.getId());
//        }
        return notebookMapper.selectCollect(notebook);
    }


//    List<Notebook> selectAllNotebook(Notebook notebook){
//
//        List<Notebook> notebooks = notebookMapper.selectAllNotebook(notebook);
//
//
//        return notebooks;
//    }

    public PageInfo<Notebook> selectAllNotebook(Notebook notebook, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, 10);
        List<Notebook> list = getRandomEightNotebooks(notebook);
        return PageInfo.of(list);
    }

    public List<Notebook> getRandomNotebooks(List<Notebook> allNotebooks, int count) {
        if (allNotebooks == null || allNotebooks.size() <= count) {
            return allNotebooks;
        }
        // 创建列表副本以避免修改原始列表
        List<Notebook> shuffled = new ArrayList<>(allNotebooks);
        // 随机打乱顺序
        Collections.shuffle(shuffled);
        // 返回前count条
        return shuffled.subList(0, count);
    }

    public List<Notebook> getRandomEightNotebooks(Notebook notebook) {
        // 1. 查询所有符合条件的笔记
        List<Notebook> allNotebooks = notebookMapper.selectAllNotebook(notebook);

        // 2. 随机选取8条
        return getRandomNotebooks(allNotebooks, 8);
    }

}