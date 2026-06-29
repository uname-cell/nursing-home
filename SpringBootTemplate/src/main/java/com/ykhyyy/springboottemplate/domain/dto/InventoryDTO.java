package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 物资库存DTO
 */
@Data
public class InventoryDTO {

    private Long id;
    private String itemName;
    private String category;
    private String unit;
    private Integer quantity;
    private Integer warningQuantity;
    private String recordType;
    private Integer changeQuantity;
    private String note;
}
