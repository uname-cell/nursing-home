package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户角色枚举
 */
@Getter
@AllArgsConstructor
public enum RoleEnum {

    ADMIN("admin", "管理员"),
    NURSE("nurse", "护理员"),
    Reception("reception", "前台"),
    LOGISTICS("logistics", "后勤员");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (RoleEnum roleEnum : values()) {
            if (roleEnum.getValue().equals(value)) {
                return roleEnum.getText();
            }
        }
        return value;
    }
}
