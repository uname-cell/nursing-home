package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 费用账单实体类
 */
@Data
@TableName("t_bill")
public class Bill {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 账单编号 */
    private String billNo;

    /** 老人ID */
    private Long elderId;

    /** 费用类型：bed-床位费，meal-餐饮费，care-护理费，other-其他 */
    private String billType;

    /** 金额 */
    private BigDecimal amount;

    /** 账单月份（YYYY-MM） */
    private String billMonth;

    /** 状态：0-未缴，1-已缴 */
    private Integer status;

    /** 缴费时间 */
    private LocalDateTime payTime;

    /** 备注 */
    private String remark;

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
