package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 老人登录请求
 */
@Data
public class ElderLoginRequest {
    private String idCard;
    private String phone;
    private String code;
}
