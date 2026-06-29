package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 星期枚举
 */
@Getter
@AllArgsConstructor
public enum WeekDayEnum {

    MONDAY(1, "周一"),
    TUESDAY(2, "周二"),
    WEDNESDAY(3, "周三"),
    THURSDAY(4, "周四"),
    FRIDAY(5, "周五"),
    SATURDAY(6, "周六"),
    SUNDAY(7, "周日");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (WeekDayEnum weekDayEnum : values()) {
            if (weekDayEnum.getValue().equals(value)) {
                return weekDayEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
