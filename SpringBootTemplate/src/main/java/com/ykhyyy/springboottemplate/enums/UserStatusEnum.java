package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户状态枚举
 */
@Getter
@AllArgsConstructor
public enum UserStatusEnum {

    DISABLED(0, "禁用"),
    NORMAL(1, "正常");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (UserStatusEnum statusEnum : values()) {
            if (statusEnum.getValue().equals(value)) {
                return statusEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
