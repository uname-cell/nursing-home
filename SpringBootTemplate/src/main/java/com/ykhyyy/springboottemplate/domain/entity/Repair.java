package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 维修记录实体类
 */
@Data
@TableName("t_repair")
public class Repair {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 房间ID */
    private Long roomId;

    /** 设施名称 */
    private String facility;

    /** 问题描述 */
    private String problem;

    /** 问题图片 */
    private String image;

    /** 报修人ID */
    private Long reporterId;

    /** 处理人ID */
    private Long handlerId;

    /** 状态：0-待处理，1-处理中，2-已完成 */
    private Integer status;

    /** 处理记录 */
    private String handleNote;

    /** 处理时间 */
    private LocalDateTime handleTime;

    /** 完成时间 */
    private LocalDateTime finishTime;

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
