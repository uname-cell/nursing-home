package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 健康记录实体类（体检/用药/护理记录）
 */
@Data
@TableName("t_health_record")
public class HealthRecord {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 老人ID */
    private Long elderId;

    /** 记录类型：checkup-体检，medication-用药，care-护理 */
    private String recordType;

    /** 记录日期 */
    private LocalDate recordDate;

    /** 血压 */
    private String bloodPressure;

    /** 心率 */
    private Integer heartRate;

    /** 血糖 */
    private BigDecimal bloodSugar;

    /** 体温 */
    private BigDecimal temperature;

    /** 体重 */
    private BigDecimal weight;

    /** 药品名称 */
    private String medicineName;

    /** 用量 */
    private String dosage;

    /** 用药频次 */
    private String frequency;

    /** 护理内容/护理计划 */
    private String careContent;

    /** 护理类型：daily-日常护理，special-特殊护理，plan-护理计划 */
    private String careType;

    /** 备注 */
    private String note;

    /** 操作人ID（护理员） */
    private Long operatorId;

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
