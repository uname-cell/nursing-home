package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户VO
 */
@Data
public class UserVO {

    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private String phone;
    private String role;
    private String roleText;
    private Integer status;
    private String statusText;
    private LocalDateTime createTime;
}
