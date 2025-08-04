package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.springboot.entity.Birds;
import org.example.springboot.entity.Category;
import org.example.springboot.entity.Notebook;

import java.util.List;

/**
 * 操作birds相关数据接口
 */
public interface BirdsMapper {
    List<Birds> selectAll(Birds birds);

    @Select("select * from `birds` where id = #{id}")
    Birds selectById(Integer id);

    int insert(Birds birds);

    int updateById(Birds birds);

    @Delete("delete from `birds` where id = #{id}")
    int deleteById(Integer id);


    @Update("update birds set count = count + 1 where id=#{id};")
    void updateCount(Integer id);

    List<Birds> selectCollect(Birds birds);

    List<Birds> selectAllBirds(Birds birds);
}