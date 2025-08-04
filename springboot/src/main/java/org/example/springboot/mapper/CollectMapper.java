package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.example.springboot.entity.Collect;
import org.example.springboot.entity.Category;

import java.util.List;

/**
 * 操作collect相关数据接口
 */
public interface CollectMapper {



    List<Collect> selectCollect(Collect collect);

    @Delete("delete from collect where fid = #{fid} and user_id=#{userId} and module=#{module};")
    void delete(Collect collect);

    @Insert("insert into collect (fid,user_id,module) values (#{fid},#{userId},#{module})")
    void insert(Collect collect);
}