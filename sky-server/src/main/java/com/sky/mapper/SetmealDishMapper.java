package com.sky.mapper;

import com.sky.entity.SetmealDish;
import com.sky.vo.DishItemVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealDishMapper {
    /**
     * 根据Dishid查询套餐id
     * @param dishIds
     * @return
     */
//    SELECT setmeal_id FROM setmeal_dish WHRER dish_id in()
    List<Long> getSetmealIdsByDishIds(List<Long> dishIds);

    /**
     * 批量插入套餐菜品数据
     * @param setmealDishes
     */
    void insertBatch(List<SetmealDish> setmealDishes);

    /**
     * 根据套餐菜品关系批量删除菜品数据
     */
    void deleteBySetmealByIds(List<Long> setmealIds);

    /**
     * 根据id查询套餐和关联的菜品数据
     * @param id
     * @return
     */
    @Select("SELECT * FROM setmeal_dish WHERE setmeal_id = #{setmealId}")
    List<SetmealDish> getBySetmealId(Long id);

    /**
     * 根据套餐id删除菜品相关数据
     * @param setmealId
     */
    @Delete("DELETE  FROM setmeal_dish WHERE setmeal_id = #{setmealId}")
    void deleteBySetmealById(Long setmealId);

    /**
     * 根据套餐id查询菜品
     * @param id
     * @return
     */
    @Select("SELECT sd.name,sd.copies,d.description,d.image " +
            "FROM dish d RIGHT JOIN setmeal_dish sd ON d.id = sd.setmeal_id WHERE sd.setmeal_id = #{setmealId}")
    List<DishItemVO> getDishBySetmealId(Long id);
}
