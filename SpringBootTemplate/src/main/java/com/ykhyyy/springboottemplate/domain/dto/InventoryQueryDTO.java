package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 物资库存查询DTO
 */
@Data
public class InventoryQueryDTO {

    private String keyword;
    private String category;
    private String recordType;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
