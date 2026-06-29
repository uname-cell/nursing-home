package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;

/**
 * 操作日志VO
 */
@Data
public class OperationLogVO {

    /** 主键ID */
    private Long id;

    /** 操作模块 */
    private String module;

    /** 操作描述 */
    private String operation;

    /** 请求方法 */
    private String method;

    /** 请求URL */
    private String requestUrl;

    /** 请求参数 */
    private String requestParams;

    /** 操作人用户名 */
    private String operatorName;

    /** 操作人角色 */
    private String operatorRole;

    /** 操作人角色文本 */
    private String operatorRoleText;

    /** 操作人IP */
    private String operatorIp;

    /** 执行时长（毫秒） */
    private Long duration;

    /** 操作状态：0-失败，1-成功 */
    private Integer status;

    /** 状态文本 */
    private String statusText;

    /** 错误信息 */
    private String errorMsg;

    /** 创建时间 */
    private String createTime;
}
