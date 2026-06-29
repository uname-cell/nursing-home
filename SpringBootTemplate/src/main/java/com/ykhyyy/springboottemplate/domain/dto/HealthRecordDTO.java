package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 健康记录DTO
 */
@Data
public class HealthRecordDTO {

    private Long id;
    private Long elderId;
    private String recordType;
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
    private String note;
}
