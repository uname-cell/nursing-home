package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 费用账单VO
 */
@Data
public class BillVO {

    private Long id;
    private String billNo;
    private Long elderId;
    private String elderName;
    private String roomInfo;
    private String billType;
    private String billTypeText;
    private BigDecimal amount;
    private String billMonth;
    private Integer status;
    private String statusText;
    private String payTime;
    private String remark;
    private String createTime;
}
