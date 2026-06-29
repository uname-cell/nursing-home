package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 用户DTO
 */
@Data
public class UserDTO {

    private Long id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String phone;
    private String role;
    private Integer status;
}
