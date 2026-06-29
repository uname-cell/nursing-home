package com.ykhyyy.springboottemplate.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 健康记录类型枚举
 */
@Getter
@AllArgsConstructor
public enum HealthRecordTypeEnum {

    CHECKUP("checkup", "体检"),
    MEDICATION("medication", "用药"),
    CARE("care", "护理");

    private final String value;
    private final String text;

    /**
     * 根据值获取文本
     */
    public static String getTextByValue(String value) {
        if (value == null) {
            return "";
        }
        for (HealthRecordTypeEnum typeEnum : values()) {
            if (typeEnum.getValue().equals(value)) {
                return typeEnum.getText();
            }
        }
        return value;
    }
}
