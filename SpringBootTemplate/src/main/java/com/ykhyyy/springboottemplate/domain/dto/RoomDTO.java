package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 房间DTO
 */
@Data
public class RoomDTO {

    private Long id;
    private String roomNo;
    private String bedNo;
    private Integer floor;
    private String roomType;
    private Integer status;
    private String facilities;
    private BigDecimal price;
}
