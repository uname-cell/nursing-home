package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 护理类型枚举
 */
@Getter
@AllArgsConstructor
public enum CareTypeEnum {

    DAILY("daily", "日常护理"),
    SPECIAL("special", "特殊护理"),
    PLAN("plan", "护理计划");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (CareTypeEnum typeEnum : values()) {
            if (typeEnum.getValue().equals(value)) {
                return typeEnum.getText();
            }
        }
        return value;
    }
}
