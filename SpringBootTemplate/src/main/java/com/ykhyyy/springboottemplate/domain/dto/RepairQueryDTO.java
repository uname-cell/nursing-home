package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 维修记录查询DTO
 */
@Data
public class RepairQueryDTO {

    private String keyword;
    private Long roomId;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
