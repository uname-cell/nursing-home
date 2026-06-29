package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 餐饮菜单DTO
 */
@Data
public class MenuDTO {

    private Long id;
    private Integer weekDay;
    private String mealType;
    private String dishes;
    private String image;
    private String note;
}
