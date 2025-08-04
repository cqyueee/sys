package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.example.springboot.entity.Sideshow;

import java.util.List;

/**
 * 操作sideshow相关数据接口
 */
public interface SideshowMapper {
    List<Sideshow> selectAll(Sideshow sideshow);

    @Select("select * from `sideshow` where id = #{id}")
    Sideshow selectById(Integer id);

    void insert(Sideshow sideshow);

    void updateById(Sideshow sideshow);

    @Delete("delete from `sideshow` where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from `sideshow` where name = #{name}")
    Sideshow selectByName(String name);


}