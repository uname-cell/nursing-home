package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 活动公告VO
 */
@Data
public class ActivityVO {

    private Long id;
    private String title;
    private String content;
    private String image;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long publisherId;
    private String publisherName;
    private Integer status;
    private String statusText;
    private LocalDateTime createTime;
}
