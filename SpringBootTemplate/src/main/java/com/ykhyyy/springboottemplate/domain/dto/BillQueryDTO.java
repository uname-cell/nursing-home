package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 费用账单查询DTO
 */
@Data
public class BillQueryDTO {

    private Long elderId;
    private String elderName;
    private String billType;
    private String billMonth;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
