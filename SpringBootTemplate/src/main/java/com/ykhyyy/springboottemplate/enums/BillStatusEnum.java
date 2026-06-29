package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 账单状态枚举
 */
@Getter
@AllArgsConstructor
public enum BillStatusEnum {

    UNPAID(0, "未缴"),
    PAID(1, "已缴");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (BillStatusEnum statusEnum : values()) {
            if (statusEnum.getValue().equals(value)) {
                return statusEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
