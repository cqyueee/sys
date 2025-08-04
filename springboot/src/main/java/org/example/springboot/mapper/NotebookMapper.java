package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.springboot.entity.Birds;
import org.example.springboot.entity.Category;
import org.example.springboot.entity.Notebook;

import java.util.List;

/**
 * 操作notebook相关数据接口
 */
public interface NotebookMapper {
    List<Notebook> selectAll(Notebook notebook);

    Notebook selectById(Integer id);

    void insert(Notebook notebook);

    void updateById(Notebook notebook);

    @Delete("delete from `notebook` where id = #{id}")
    void deleteById(Integer id);

    @Update("update notebook set count = count + 1 where id=#{id};")
    void updateCount(Integer id);

    List<Notebook> selectCollect(Notebook notebook);



    List<Notebook> selectAllNotebook(Notebook notebook);

}