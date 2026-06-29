package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;

/**
 * 登录返回VO
 */
@Data
public class LoginVO {

    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private String phone;
    private String role;
    private String roleText;
    private String token;
}
