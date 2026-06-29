package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;

/**
 * 体检统计VO
 */
@Data
public class CheckupStatsVO {

    /** 体检总数 */
    private Long totalCount;

    /** 今日体检数 */
    private Long todayCount;

    /** 本周体检数 */
    private Long weekCount;

    /** 异常记录数（血压/心率/血糖/体温异常） */
    private Long abnormalCount;
}
