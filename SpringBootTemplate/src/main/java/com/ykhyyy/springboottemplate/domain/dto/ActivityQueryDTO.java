package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 活动公告查询DTO
 */
@Data
public class ActivityQueryDTO {

    private String keyword;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
