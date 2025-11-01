package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

/**
 *
 * @Author 刘凯
 * @date 2025年10月11日15:25
 */
@Mapper
public interface UserMapper {
    /**
     * 根据OpenId查询用户
     * @param opedId
     * @return
     */
    @Select("SELECT * FROM user WHERE openid = #{openid}")
    User getByOpedId(String opedId);



    /**
     * 插入数据
     * @param user
     */
    void insert(User user);

    /**
     * 查询当前用户信息
     * @param userId
     * @return
     */
    @Select("select * from user where id=#{id}")
    User getById(Long userId);

    /**
     * 根据动态条件统计用户数量
     * @param map
     * @return
     */
    Integer countByMap(Map map);
}
