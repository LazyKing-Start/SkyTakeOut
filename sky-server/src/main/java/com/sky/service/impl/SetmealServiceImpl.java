package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.Setmeal;
import com.sky.entity.SetmealDish;
import com.sky.exception.DeletionNotAllowedException;
import com.sky.exception.SetmealEnableFailedException;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.result.PageResult;
import com.sky.service.SetmealService;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

/**
 *
 * @Author 刘凯
 * @date 2025年10月06日22:33
 */
@Service
@Slf4j
public class SetmealServiceImpl implements SetmealService {
    @Autowired
    private SetmealMapper setmealMapper;
    @Autowired
    private SetmealDishMapper setmealDishMapper;
    @Autowired
    private DishMapper dishMapper;

    /**
     * 新增套餐，同时需要保存套餐和菜品的关联关系
     * @param setmealDTO
     */
    @Override
    @Transactional
    public void saveWithDish(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO,setmeal);
//        向套餐表中插入一条数据
        setmealMapper.insert(setmeal);
//        获取插入数据的套餐id
        Long setmealId = setmeal.getId();
//        向套餐关联菜品表插入数据
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        if (setmealDishes != null && !setmealDishes.isEmpty()){
            for (SetmealDish setmealDish : setmealDishes) {
                setmealDish.setSetmealId(setmealId);
            }
            log.info("套餐id:{}",setmealId);
//            保存套餐和菜品的关联关系
            setmealDishMapper.insertBatch(setmealDishes);
        }
    }

    /**
     * 套餐分页查询接口
     * @param setmealPageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO) {
        PageHelper.startPage(setmealPageQueryDTO.getPage(),setmealPageQueryDTO.getPageSize());
        Page<SetmealVO> page = setmealMapper.pageQuery(setmealPageQueryDTO);
        Long total = page.getTotal();
        List<SetmealVO> setmeals = page.getResult();
        return new PageResult(total,setmeals);
    }

    /**
     * 批量删除套餐接口
     * @param ids
     */
    @Override
    @Transactional
    public void deleteBatch(List<Long> ids) {
//      判断当前套餐是否可以删除----是否存在起售中的套餐
        for (Long id : ids) {
            Setmeal  setmeal = setmealMapper.getId(id);
            if(setmeal.getStatus().equals(StatusConstant.ENABLE)){
//                套餐起售中不能删除
                throw new DeletionNotAllowedException(MessageConstant.SETMEAL_ON_SALE);
            }
        }
//      根据id批量删除套餐数据
        setmealMapper.deleteBatch(ids);
//        删除套餐和菜品关联信息
        setmealDishMapper.deleteBySetmealByIds(ids);
    }

    /**
     * 起售停售套餐
     * @param status
     * @param id
     */
    @Override
    public void startOrStop(Integer status, Long id) {
//        起售套餐时,如果套餐内菜品未起售,则套餐也不能起售
        if (status.equals(StatusConstant.ENABLE)) {
//            获取套餐内菜品信息
            List<Dish> dishList = dishMapper.getBySetmealById(id);
            if (dishList != null && !dishList.isEmpty()) {
                for (Dish dish : dishList) {
//                    如果菜品未起售则抛出异常
                   if(dish.getStatus().equals(StatusConstant.DISABLE)){
                       throw new SetmealEnableFailedException(MessageConstant.SETMEAL_ENABLE_FAILED);
                   }
                }
            }
        }
        Setmeal setmeal = Setmeal.builder().status(status).id(id).build();
        setmealMapper.update(setmeal);
    }

    /**
     * 根据id查询套餐和关联的菜品数据
     * @param id
     * @return
     */
    @Override
    public SetmealVO getSetmealById(Long id) {
//        通过id获取套餐信息
        Setmeal setmeal = setmealMapper.getId(id);
//        根据套餐id获取关联菜品数据
        List<SetmealDish> setmealDishes = setmealDishMapper.getBySetmealId(id);
//        将后端数据进行回显
        SetmealVO   setmealVO = new SetmealVO();
        BeanUtils.copyProperties(setmeal,setmealVO);
        setmealVO.setSetmealDishes(setmealDishes);
        return setmealVO;
    }

    /**
     * 修改套餐
     * @param setmealDTO
     */
    @Override
    public void update(SetmealDTO setmealDTO) {
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealDTO,setmeal);
//        修改套餐表
        setmealMapper.update(setmeal);
//        获取套餐id
        Long setmealId = setmeal.getId();
//        删除套餐和菜品关联信息,即删除setmeal_dish表
        setmealDishMapper.deleteBySetmealById(setmealId);

//        重新获取套餐菜品相关数据
        List<SetmealDish> setmealDishes = setmealDTO.getSetmealDishes();
        for (SetmealDish setmealDish : setmealDishes) {
            setmealDish.setSetmealId(setmealId);
        }
//        重新插入套餐和菜品关联信息,即向setmeadl_dish表插入数据
        setmealDishMapper.insertBatch(setmealDishes);
    }

    /**
     * 根据分类id查询套餐
     *
     * @param categoryId
     */
    @Override
    public List<Setmeal> getSetmealByCategoryId(Setmeal setmeal) {
        List<Setmeal> setmealList = setmealMapper.list(setmeal);
        return setmealList;
    }

    @Override
    public List<DishItemVO> getDishBySetmealId(Long id) {
        List<DishItemVO> dishItemVOList = setmealDishMapper.getDishBySetmealId(id);
        return dishItemVOList;
    }
}
