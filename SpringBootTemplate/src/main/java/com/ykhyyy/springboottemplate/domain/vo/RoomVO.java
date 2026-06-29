package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 房间VO
 */
@Data
public class RoomVO {

    private Long id;
    private String roomNo;
    private String bedNo;
    private Integer floor;
    private String roomType;
    private String roomTypeText;
    private Integer status;
    private String statusText;
    private String facilities;
    private BigDecimal price;
    private Long elderId;
    private String elderName;
    private String roomInfo;
    private LocalDateTime createTime;
}
