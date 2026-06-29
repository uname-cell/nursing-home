package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Inventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 物资库存Mapper
 */
@Mapper
public interface InventoryMapper extends BaseMapper<Inventory> {

    /**
     * 原子更新库存数量
     * @param id 物资ID
     * @param quantity 变化数量（正数增加，负数减少）
     * @return 影响行数
     */
    @Update("UPDATE t_inventory SET quantity = quantity + #{quantity}, update_time = NOW() WHERE id = #{id} AND deleted = 0 AND quantity + #{quantity} >= 0")
    int updateQuantity(@Param("id") Long id, @Param("quantity") Integer quantity);

    /**
     * 原子更新库存数量和操作人
     * @param id 物资ID
     * @param quantity 变化数量（正数增加，负数减少）
     * @param operatorId 操作人ID
     * @return 影响行数
     */
    @Update("UPDATE t_inventory SET quantity = quantity + #{quantity}, operator_id = #{operatorId}, update_time = NOW() WHERE id = #{id} AND deleted = 0 AND quantity + #{quantity} >= 0")
    int updateQuantityAndOperator(@Param("id") Long id, @Param("quantity") Integer quantity, @Param("operatorId") Long operatorId);
}
