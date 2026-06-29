package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 床位状态枚举
 */
@Getter
@AllArgsConstructor
public enum RoomStatusEnum {

    EMPTY(0, "空床"),
    OCCUPIED(1, "入住"),
    MAINTENANCE(2, "维修中");

    private final Integer value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(Integer value) {
        if (value == null) {
            return "";
        }
        for (RoomStatusEnum statusEnum : values()) {
            if (statusEnum.getValue().equals(value)) {
                return statusEnum.getText();
            }
        }
        return String.valueOf(value);
    }
}
