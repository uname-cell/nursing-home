package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 物资库存VO
 */
@Data
public class InventoryVO {

    private Long id;
    private String itemName;
    private String category;
    private String unit;
    private Integer quantity;
    private Integer warningQuantity;
    private Boolean isWarning;
    private String recordType;
    private String recordTypeText;
    private Integer changeQuantity;
    private Long operatorId;
    private String operatorName;
    private String note;
    private LocalDateTime createTime;
}
