package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 修改密码DTO
 */
@Data
public class PasswordDTO {

    private String oldPassword;
    private String newPassword;
}
