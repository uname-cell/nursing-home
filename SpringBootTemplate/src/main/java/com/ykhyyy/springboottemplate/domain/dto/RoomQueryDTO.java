package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 房间查询DTO
 */
@Data
public class RoomQueryDTO {

    private String roomNo;
    private Integer floor;
    private String roomType;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
