package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.DishFlavor;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishFlavorMapper {
    /**
     * 批量插入菜品口味数据
     * @param flavors
     */
    void insertBatch(List<DishFlavor> flavors);

    /**
     * 根据菜品Id删除口味数据
     * @param id
     */
    @Delete("DELETE FROM dish_flavor WHERE dish_id = #{dish_id}")
    void deleteByDishId(Long id);

    /**
     * 根据菜品id集合批量删除口味数据
     * @param dishIds
     */
    void deleteByDishIds(List<Long> dishIds);

    /**
     *根据菜品id查询口味数据
     * @return
     */
    @Select("SELECT * FROM dish_flavor WHERE dish_id = #{dish_id}")
    List<DishFlavor> getByDishId(Long dishId);
}
