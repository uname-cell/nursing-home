package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 费用账单DTO
 */
@Data
public class BillDTO {

    private Long id;
    private String billNo;
    private Long elderId;
    private String billType;
    private BigDecimal amount;
    private String billMonth;
    private Integer status;
    private String remark;
}
