package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 餐饮菜单VO
 */
@Data
public class MenuVO {

    private Long id;
    private Integer weekDay;
    private String weekDayText;
    private String mealType;
    private String mealTypeText;
    private String dishes;
    private String image;
    private String note;
    private Long operatorId;
    private String operatorName;
    private LocalDateTime createTime;
}
