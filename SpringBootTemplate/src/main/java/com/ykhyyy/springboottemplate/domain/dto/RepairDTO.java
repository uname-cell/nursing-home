package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 维修记录DTO
 */
@Data
public class RepairDTO {

    private Long id;
    private Long roomId;
    private String facility;
    private String problem;
    private String image;
    private Long reporterId;
    private Long handlerId;
    private Integer status;
    private String handleNote;
}
