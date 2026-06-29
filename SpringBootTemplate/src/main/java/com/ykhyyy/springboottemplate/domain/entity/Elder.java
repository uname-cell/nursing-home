package com.ykhyyy.springboottemplate.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 老人实体类
 */
@Data
@TableName("t_elder")
public class Elder {

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 老人姓名 */
    private String name;

    /** 性别：0-女，1-男 */
    private Integer gender;

    /** 年龄 */
    private Integer age;

    /** 身份证号 */
    private String idCard;

    /** 联系电话 */
    private String phone;

    /** 照片 */
    private String avatar;

    /** 房间ID */
    private Long roomId;

    /** 入住日期 */
    private LocalDate checkInDate;

    /** 退住日期 */
    private LocalDate checkOutDate;

    /** 状态：0-已退住，1-在住 */
    private Integer status;

    /** 家属姓名 */
    private String familyName;

    /** 家属电话 */
    private String familyPhone;

    /** 与老人关系 */
    private String familyRelation;

    /** 紧急联系人姓名 */
    private String emergencyName;

    /** 紧急联系人电话 */
    private String emergencyPhone;

    /** 病史 */
    private String medicalHistory;

    /** 过敏史 */
    private String allergy;

    /** 饮食禁忌 */
    private String dietaryTaboo;

    /** 健康备注 */
    private String healthNote;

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
