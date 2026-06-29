package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.InventoryDTO;
import com.ykhyyy.springboottemplate.domain.dto.InventoryQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.InventoryVO;

import java.util.List;

/**
 * 物资库存服务接口
 */
public interface InventoryService {

    /**
     * 分页查询库存
     */
    IPage<InventoryVO> pageList(InventoryQueryDTO dto);

    /**
     * 获取库存列表
     */
    List<InventoryVO> getStockList();

    /**
     * 获取预警库存列表
     */
    List<InventoryVO> getWarningList();

    /**
     * 根据ID获取库存
     */
    InventoryVO getById(Long id);

    /**
     * 新增库存物资
     */
    void add(InventoryDTO dto);

    /**
     * 更新库存物资
     */
    void update(InventoryDTO dto);

    /**
     * 入库操作
     */
    void stockIn(Long id, Integer quantity, String note);

    /**
     * 出库操作
     */
    void stockOut(Long id, Integer quantity, String note);

    /**
     * 删除物资
     */
    void delete(Long id);
}
