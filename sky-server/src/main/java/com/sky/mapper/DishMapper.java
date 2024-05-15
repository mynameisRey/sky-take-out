package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface DishMapper {

    /**
     * 根据分类id查询菜品数量
     *
     * @param categoryId
     * @return
     */
    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);

    /**
     * 新增菜品
     *
     * @param dish
     */
    @AutoFill(value = OperationType.INSERT)
    void insert(Dish dish);

    /**
     * 菜品分页查询
     *
     * @param dishPageQueryDTO
     * @return
     */
    Page<DishVO> list(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 根据id查询菜品
     *
     * @param id
     */
    @Select("select * from dish where id = #{id};")
    Dish getById(Long id);

    /**
     * 根据分类id查询菜品
     *
     * @param map
     * @return
     */
    //@Select("select * from dish where category_id = #{categoryId};")
    List<Dish> getByCategoryId(Map map);

    /**
     * 菜品起售、停售
     * @param dish
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Dish dish);

    /**
     * 批量删除菜品
     * @param ids
     */
    void delete(List<Long> ids);

    /**
     * 根据菜品id集合批量删除菜品
     * @param ids
     */
    void deleteByIds(List<Long> ids);

    @Select("select count(id) from dish where status = #{status}")
    Integer overviewDishes(Integer status);

    @Select("select count(*) from setmeal_dish sd left join dish d on sd.dish_id = d.id " +
            "where d.status = #{status} and sd.setmeal_id = #{setmealId}")
    Integer countByStatus(Integer status, Long setmealId);
}
