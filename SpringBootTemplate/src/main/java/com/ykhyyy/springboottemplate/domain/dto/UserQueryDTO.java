package com.ykhyyy.springboottemplate.domain.dto;

import lombok.Data;

/**
 * 用户查询DTO
 */
@Data
public class UserQueryDTO {

    private String keyword;
    private String role;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
