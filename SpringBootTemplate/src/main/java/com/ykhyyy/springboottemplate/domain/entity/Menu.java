package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 餐饮菜单实体类
 */
@Data
@TableName("t_menu")
public class Menu {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 星期几：1-7 */
    private Integer weekDay;

    /** 餐次：breakfast-早餐，lunch-午餐，dinner-晚餐 */
    private String mealType;

    /** 菜品内容 */
    private String dishes;

    /** 菜品图片 */
    private String image;

    /** 备注 */
    private String note;

    /** 操作人ID */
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
