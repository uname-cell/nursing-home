package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 餐次类型枚举
 */
@Getter
@AllArgsConstructor
public enum MealTypeEnum {

    BREAKFAST("breakfast", "早餐"),
    LUNCH("lunch", "午餐"),
    DINNER("dinner", "晚餐");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (MealTypeEnum typeEnum : values()) {
            if (typeEnum.getValue().equals(value)) {
                return typeEnum.getText();
            }
        }
        return value;
    }
}
