package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 老人状态枚举
 */
@Getter
@AllArgsConstructor
public enum ElderStatusEnum {

    CHECKED_OUT(0, "已退住"),
    LIVING(1, "在住");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (ElderStatusEnum statusEnum : values()) {
            if (statusEnum.getValue().equals(value)) {
                return statusEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
