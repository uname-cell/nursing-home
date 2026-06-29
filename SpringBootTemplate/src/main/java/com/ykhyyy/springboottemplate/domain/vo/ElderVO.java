package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 老人VO
 */
@Data
public class ElderVO {

    private Long id;
    private String name;
    private Integer gender;
    private String genderText;
    private Integer age;
    private String idCard;
    private String phone;
    private String avatar;
    private Long roomId;
    private String roomNo;
    private String bedNo;
    private String roomInfo;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer status;
    private String statusText;
    private String familyName;
    private String familyPhone;
    private String familyRelation;
    private String emergencyName;
    private String emergencyPhone;
    private String medicalHistory;
    private String allergy;
    private String dietaryTaboo;
    private String healthNote;
    private LocalDateTime createTime;
}
