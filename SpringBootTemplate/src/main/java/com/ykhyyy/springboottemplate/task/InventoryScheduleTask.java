package com.ykhyyy.springboottemplate.task;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ykhyyy.springboottemplate.domain.entity.Inventory;
import com.ykhyyy.springboottemplate.mapper.InventoryMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 库存定时任务
 */
@Component
@Slf4j
public class InventoryScheduleTask {

    @Autowired
    private InventoryMapper inventoryMapper;

    /**
     * 库存预警检查任务
     * 每2分钟执行一次
     */
    @Scheduled(fixedRate = 120000)
    public void checkInventoryWarning() {
        log.info("开始执行库存预警检查任务...");

        try {
            // 查询库存预警物资
            LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Inventory::getRecordType, "stock")
                    .apply("quantity < warning_quantity");

            List<Inventory> warningItems = inventoryMapper.selectList(wrapper);

            if (!warningItems.isEmpty()) {
                log.warn("发现{}个物资库存预警", warningItems.size());
                for (Inventory item : warningItems) {
                    log.warn("物资预警: {} 当前库存:{} 预警值:{}",
                            item.getItemName(), item.getQuantity(), item.getWarningQuantity());
                }
            }
        } catch (Exception e) {
            log.error("库存预警检查任务执行失败", e);
        }
    }
}
