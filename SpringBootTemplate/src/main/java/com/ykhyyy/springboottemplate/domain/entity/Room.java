package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 房间床位实体类
 */
@Data
@TableName("t_room")
public class Room {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 房间号 */
    private String roomNo;

    /** 床位号 */
    private String bedNo;

    /** 楼层 */
    private Integer floor;

    /** 房间类型：single-单人间，double-双人间，multi-多人间 */
    private String roomType;

    /** 状态：0-空床，1-入住，2-维修中 */
    private Integer status;

    /** 房间设施描述 */
    private String facilities;

    /** 床位价格（月） */
    private BigDecimal price;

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
