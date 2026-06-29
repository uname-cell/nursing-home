package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 物资库存实体类
 */
@Data
@TableName("t_inventory")
public class Inventory {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 物资名称 */
    private String itemName;

    /** 物资分类 */
    private String category;

    /** 单位 */
    private String unit;

    /** 当前库存数量 */
    private Integer quantity;

    /** 预警数量 */
    private Integer warningQuantity;

    /** 记录类型：stock-库存，in-入库，out-出库 */
    private String recordType;

    /** 变动数量 */
    private Integer changeQuantity;

    /** 操作人ID */
    private Long operatorId;

    /** 备注 */
    private String note;

    /** 逻辑删除：0-未删除，1-已删除 */
    @TableLogic
    private Integer deleted;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
