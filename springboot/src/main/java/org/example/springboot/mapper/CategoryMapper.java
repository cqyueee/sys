package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.example.springboot.entity.Category;

import java.util.List;

/**
 * 操作category相关数据接口
 */
public interface CategoryMapper {
    List<Category> selectAll(Category category);

    @Select("select * from `category` where id = #{id}")
    Category selectById(Integer id);

    void insert(Category category);

    void updateById(Category category);

    @Delete("delete from `category` where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from `category` where name = #{name}")
    Category selectByName(String name);


}