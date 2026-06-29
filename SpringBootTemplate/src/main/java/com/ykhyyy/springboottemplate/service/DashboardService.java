package com.ykhyyy.springboottemplate.service;

import com.ykhyyy.springboottemplate.domain.vo.DashboardVO;

/**
 * 首页统计服务接口
 */
public interface DashboardService {

    /**
     * 获取管理员首页数据
     */
    DashboardVO getAdminDashboard();

    /**
     * 获取护理员首页数据
     */
    DashboardVO getNurseDashboard();

    /**
     * 获取后勤员首页数据
     */
    DashboardVO getLogisticsDashboard();

    DashboardVO getReceptionDashboard();
}
