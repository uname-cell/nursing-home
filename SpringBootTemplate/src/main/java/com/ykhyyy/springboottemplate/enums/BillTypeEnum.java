package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 账单类型枚举
 */
@Getter
@AllArgsConstructor
public enum BillTypeEnum {

    BED("bed", "床位费"),
    MEAL("meal", "餐饮费"),
    CARE("care", "护理费"),
    OTHER("other", "其他");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (BillTypeEnum typeEnum : values()) {
            if (typeEnum.getValue().equals(value)) {
                return typeEnum.getText();
            }
        }
        return value;
    }
}
