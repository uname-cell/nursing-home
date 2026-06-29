package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 操作日志查询DTO
 */
@Data
public class OperationLogQueryDTO {

    /** 操作模块 */
    private String module;

    /** 操作人用户名 */
    private String operatorName;

    /** 操作状态：0-失败，1-成功 */
    private Integer status;

    /** 开始日期 */
    private String startDate;

    /** 结束日期 */
    private String endDate;

    /** 当前页码 */
    private Integer pageNum = 1;

    /** 每页条数 */
    private Integer pageSize = 10;
}
