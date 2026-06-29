package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 餐饮菜单查询DTO
 */
@Data
public class MenuQueryDTO {

    private Integer weekDay;
    private String mealType;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
