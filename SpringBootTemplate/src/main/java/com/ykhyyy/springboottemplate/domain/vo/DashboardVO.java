package com.ykhyyy.springboottemplate.domain.vo;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

/**
 * 首页统计VO
 */
@Data
public class DashboardVO {

    /** 老人总数 */
    private Long elderCount;
    
    /** 在住老人数 */
    private Long elderInCount;
    
    /** 空床位数 */
    private Long emptyBedCount;
    
    /** 维修中床位数 */
    private Long repairBedCount;
    
    /** 待处理维修数 */
    private Long pendingRepairCount;
    
    /** 未缴账单数 */
    private Long unpaidBillCount;
    
    /** 未缴金额 */
    private BigDecimal unpaidAmount;
    
    /** 库存预警数 */
    private Long warningInventoryCount;
    
    /** 今日体检数 */
    private Long todayCheckupCount;
    
    /** 今日用药数 */
    private Long todayMedicationCount;
    
    /** 近期活动列表 */
    private List<ActivityVO> recentActivities;
    
    /** 待处理维修列表 */
    private List<RepairVO> pendingRepairs;
    
    /** 今日菜单 */
    private List<MenuVO> todayMenus;
}
