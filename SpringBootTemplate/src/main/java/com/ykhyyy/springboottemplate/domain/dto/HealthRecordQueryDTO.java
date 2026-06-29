package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 健康记录查询DTO
 */
@Data
public class HealthRecordQueryDTO {

    private Long elderId;
    private String recordType;
    private String careType;
    private String startDate;
    private String endDate;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
