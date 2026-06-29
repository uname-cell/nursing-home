package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;
import java.time.LocalDate;

/**
 * 老人DTO
 */
@Data
public class ElderDTO {

    private Long id;
    private String name;
    private Integer gender;
    private Integer age;
    private String idCard;
    private String phone;
    private String avatar;
    private Long roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer status;
    private String familyName;
    private String familyPhone;
    private String familyRelation;
    private String emergencyName;
    private String emergencyPhone;
    private String medicalHistory;
    private String allergy;
    private String dietaryTaboo;
    private String healthNote;
}
