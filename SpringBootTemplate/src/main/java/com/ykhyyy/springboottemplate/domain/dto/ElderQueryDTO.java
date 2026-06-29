package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 老人查询DTO
 */
@Data
public class ElderQueryDTO {

    private String keyword;
    private Long roomId;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
