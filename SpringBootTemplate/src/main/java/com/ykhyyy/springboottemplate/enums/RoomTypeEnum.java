package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 房间类型枚举
 */
@Getter
@AllArgsConstructor
public enum RoomTypeEnum {

    SINGLE("single", "单人间"),
    DOUBLE("double", "双人间"),
    MULTI("multi", "多人间");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (RoomTypeEnum typeEnum : values()) {
            if (typeEnum.getValue().equals(value)) {
                return typeEnum.getText();
            }
        }
        return value;
    }
}
