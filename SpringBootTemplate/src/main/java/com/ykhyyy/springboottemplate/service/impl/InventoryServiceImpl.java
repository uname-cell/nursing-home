package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.InventoryDTO;
import com.ykhyyy.springboottemplate.domain.dto.InventoryQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Inventory;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.InventoryVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.InventoryMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.InventoryService;
import com.ykhyyy.springboottemplate.utils.UserContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 物资库存服务实现
 */
@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public IPage<InventoryVO> pageList(InventoryQueryDTO dto) {
        Page<Inventory> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.like(Inventory::getItemName, dto.getKeyword());
        }
        if (StringUtils.hasText(dto.getCategory())) {
            wrapper.eq(Inventory::getCategory, dto.getCategory());
        }
        // 默认只查询库存记录，不显示入库/出库记录
        if (StringUtils.hasText(dto.getRecordType())) {
            wrapper.eq(Inventory::getRecordType, dto.getRecordType());
        } else {
            wrapper.eq(Inventory::getRecordType, "stock");
        }
        wrapper.orderByDesc(Inventory::getCreateTime);
        IPage<Inventory> inventoryPage = inventoryMapper.selectPage(page, wrapper);
        return inventoryPage.convert(this::convertToVO);
    }

    @Override
    public List<InventoryVO> getStockList() {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Inventory::getRecordType, "stock");
        wrapper.orderByAsc(Inventory::getItemName);
        return inventoryMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<InventoryVO> getWarningList() {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Inventory::getRecordType, "stock");
        wrapper.apply("quantity <= warning_quantity");
        wrapper.orderByAsc(Inventory::getQuantity);
        return inventoryMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public InventoryVO getById(Long id) {
        Inventory inventory = inventoryMapper.selectById(id);
        if (inventory == null) {
            throw new BusinessException("物资不存在");
        }
        return convertToVO(inventory);
    }

    @Override
    public void add(InventoryDTO dto) {
        Inventory inventory = new Inventory();
        BeanUtils.copyProperties(dto, inventory);
        inventory.setRecordType("stock");
        inventory.setOperatorId(UserContext.getCurrentUserId());
        inventoryMapper.insert(inventory);
    }

    @Override
    public void update(InventoryDTO dto) {
        Inventory inventory = inventoryMapper.selectById(dto.getId());
        if (inventory == null) {
            throw new BusinessException("物资不存在");
        }
        BeanUtils.copyProperties(dto, inventory);
        inventory.setOperatorId(UserContext.getCurrentUserId());
        inventoryMapper.updateById(inventory);
    }

    @Override
    public void stockIn(Long id, Integer quantity, String note) {
        Inventory inventory = inventoryMapper.selectById(id);
        if (inventory == null) {
            throw new BusinessException("物资不存在");
        }
        Long currentUserId = UserContext.getCurrentUserId();
        // 使用原子操作更新库存数量和操作人
        int rows = inventoryMapper.updateQuantityAndOperator(id, quantity, currentUserId);
        if (rows == 0) {
            throw new BusinessException("库存更新失败");
        }
        // 记录入库记录
        Inventory record = new Inventory();
        record.setItemName(inventory.getItemName());
        record.setCategory(inventory.getCategory());
        record.setUnit(inventory.getUnit());
        record.setRecordType("in");
        record.setChangeQuantity(quantity);
        record.setOperatorId(currentUserId);
        record.setNote(note);
        inventoryMapper.insert(record);
    }

    @Override
    public void stockOut(Long id, Integer quantity, String note) {
        Inventory inventory = inventoryMapper.selectById(id);
        if (inventory == null) {
            throw new BusinessException("物资不存在");
        }
        Long currentUserId = UserContext.getCurrentUserId();
        // 使用原子操作更新库存数量和操作人（原子操作会校验库存是否充足）
        int rows = inventoryMapper.updateQuantityAndOperator(id, -quantity, currentUserId);
        if (rows == 0) {
            throw new BusinessException("库存不足或更新失败");
        }
        // 记录出库记录
        Inventory record = new Inventory();
        record.setItemName(inventory.getItemName());
        record.setCategory(inventory.getCategory());
        record.setUnit(inventory.getUnit());
        record.setRecordType("out");
        record.setChangeQuantity(-quantity);
        record.setOperatorId(currentUserId);
        record.setNote(note);
        inventoryMapper.insert(record);
    }

    @Override
    public void delete(Long id) {
        inventoryMapper.deleteById(id);
    }

    private InventoryVO convertToVO(Inventory inventory) {
        InventoryVO vo = new InventoryVO();
        BeanUtils.copyProperties(inventory, vo);
        vo.setRecordTypeText(getRecordTypeText(inventory.getRecordType()));
        vo.setIsWarning(inventory.getQuantity() != null && inventory.getWarningQuantity() != null 
                && inventory.getQuantity() <= inventory.getWarningQuantity());
        // 查询操作人
        if (inventory.getOperatorId() != null) {
            User user = userMapper.selectById(inventory.getOperatorId());
            if (user != null) {
                vo.setOperatorName(user.getNickname());
            }
        }
        return vo;
    }

    private String getRecordTypeText(String recordType) {
        if (recordType == null) return "";
        switch (recordType) {
            case "stock": return "库存";
            case "in": return "入库";
            case "out": return "出库";
            default: return recordType;
        }
    }
}
