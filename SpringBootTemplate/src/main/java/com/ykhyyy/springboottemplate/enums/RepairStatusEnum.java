package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 维修状态枚举
 */
@Getter
@AllArgsConstructor
public enum RepairStatusEnum {

    PENDING(0, "待处理"),
    PROCESSING(1, "处理中"),
    COMPLETED(2, "已完成");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (RepairStatusEnum statusEnum : values()) {
            if (statusEnum.getValue().equals(value)) {
                return statusEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
