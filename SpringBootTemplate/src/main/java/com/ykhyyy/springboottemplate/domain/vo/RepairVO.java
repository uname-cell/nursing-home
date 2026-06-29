package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 维修记录VO
 */
@Data
public class RepairVO {

    private Long id;
    private Long roomId;
    private String roomNo;
    private String bedNo;
    private String roomInfo;
    private String facility;
    private String problem;
    private String image;
    private Long reporterId;
    private String reporterName;
    private Long handlerId;
    private String handlerName;
    private Integer status;
    private String statusText;
    private String handleNote;
    private LocalDateTime handleTime;
    private LocalDateTime finishTime;
    private LocalDateTime createTime;
}
