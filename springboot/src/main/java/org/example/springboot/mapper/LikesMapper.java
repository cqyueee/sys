package org.example.springboot.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.example.springboot.entity.Likes;

import java.util.List;

/**
 * 操作likes相关数据接口
 */
public interface LikesMapper {



    List<Likes> selectLikes(Likes likes);
    @Delete("delete from likes where fid = #{fid} and user_id=#{userId}")
    void delete(Likes likes);

    @Insert("insert into likes (fid,user_id) values (#{fid},#{userId})")
    void insert(Likes likes);
}