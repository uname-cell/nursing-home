package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 健康记录VO
 */
@Data
public class HealthRecordVO {

    private Long id;
    private Long elderId;
    private String elderName;
    private String roomInfo;
    private String recordType;
    private String recordTypeText;
    private LocalDate recordDate;
    private String bloodPressure;
    private Integer heartRate;
    private BigDecimal bloodSugar;
    private BigDecimal temperature;
    private BigDecimal weight;
    private String medicineName;
    private String dosage;
    private String frequency;
    private String careContent;
    private String careType;
    private String careTypeText;
    private String note;
    private Long operatorId;
    private String operatorName;
    private LocalDateTime createTime;
}
