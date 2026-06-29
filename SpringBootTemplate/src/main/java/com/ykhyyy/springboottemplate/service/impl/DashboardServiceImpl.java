package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ykhyyy.springboottemplate.domain.entity.*;
import com.ykhyyy.springboottemplate.domain.vo.*;
import com.ykhyyy.springboottemplate.mapper.*;
import com.ykhyyy.springboottemplate.service.ActivityService;
import com.ykhyyy.springboottemplate.service.DashboardService;
import com.ykhyyy.springboottemplate.service.MenuService;
import com.ykhyyy.springboottemplate.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 首页统计服务实现
 */
@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private ElderMapper elderMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private RepairMapper repairMapper;

    @Autowired
    private BillMapper billMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Autowired
    private HealthRecordMapper healthRecordMapper;

    @Autowired
    private ActivityService activityService;

    @Autowired
    private RepairService repairService;

    @Autowired
    private MenuService menuService;

    @Override
    public DashboardVO getAdminDashboard() {
        DashboardVO vo = new DashboardVO();
        
        // 老人统计（使用聚合查询）
        vo.setElderCount(elderMapper.selectCount(new LambdaQueryWrapper<Elder>()));
        vo.setElderInCount(elderMapper.selectCount(new LambdaQueryWrapper<Elder>().eq(Elder::getStatus, 1)));
        
        // 床位统计（使用聚合查询）
        vo.setEmptyBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 0)));
        vo.setRepairBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 2)));
        
        // 维修统计（使用聚合查询）
        vo.setPendingRepairCount(repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 0)));
        
        // 账单统计（使用聚合查询）
        vo.setUnpaidBillCount(billMapper.selectCount(new LambdaQueryWrapper<Bill>().eq(Bill::getStatus, 0)));
        // 计算未缴金额
        LambdaQueryWrapper<Bill> unpaidWrapper = new LambdaQueryWrapper<>();
        unpaidWrapper.eq(Bill::getStatus, 0);
        List<Bill> unpaidBills = billMapper.selectList(unpaidWrapper);
        BigDecimal totalUnpaid = unpaidBills.stream()
                .map(Bill::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setUnpaidAmount(totalUnpaid);
        
        // 库存预警统计（使用聚合查询）
        LambdaQueryWrapper<Inventory> warningWrapper = new LambdaQueryWrapper<>();
        warningWrapper.eq(Inventory::getRecordType, "stock");
        warningWrapper.apply("quantity <= warning_quantity");
        vo.setWarningInventoryCount(inventoryMapper.selectCount(warningWrapper));
        
        // 今日体检数（使用聚合查询）
        LambdaQueryWrapper<HealthRecord> checkupWrapper = new LambdaQueryWrapper<>();
        checkupWrapper.eq(HealthRecord::getRecordType, "checkup");
        checkupWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayCheckupCount(healthRecordMapper.selectCount(checkupWrapper));
        
        // 今日用药数（使用聚合查询）
        LambdaQueryWrapper<HealthRecord> medicationWrapper = new LambdaQueryWrapper<>();
        medicationWrapper.eq(HealthRecord::getRecordType, "medication");
        medicationWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayMedicationCount(healthRecordMapper.selectCount(medicationWrapper));
        
        // 近期活动
        vo.setRecentActivities(activityService.getRecentActivities());
        
        // 待处理维修
        vo.setPendingRepairs(repairService.getPendingRepairs());
        
        // 今日菜单
        vo.setTodayMenus(menuService.getTodayMenus());
        
        return vo;
    }

    @Override
    public DashboardVO getNurseDashboard() {
        DashboardVO vo = new DashboardVO();
        
        // 护理员关注的统计数据
        vo.setElderInCount(elderMapper.selectCount(new LambdaQueryWrapper<Elder>().eq(Elder::getStatus, 1)));
        
        // 今日体检数
        LambdaQueryWrapper<HealthRecord> checkupWrapper = new LambdaQueryWrapper<>();
        checkupWrapper.eq(HealthRecord::getRecordType, "checkup");
        checkupWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayCheckupCount(healthRecordMapper.selectCount(checkupWrapper));
        
        // 今日用药数
        LambdaQueryWrapper<HealthRecord> medicationWrapper = new LambdaQueryWrapper<>();
        medicationWrapper.eq(HealthRecord::getRecordType, "medication");
        medicationWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayMedicationCount(healthRecordMapper.selectCount(medicationWrapper));
        
        // 维修中床位数（只读）
        vo.setRepairBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 2)));
        
        // 待处理维修数
        vo.setPendingRepairCount(repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 0)));
        
        // 近期活动
        vo.setRecentActivities(activityService.getRecentActivities());
        
        // 待处理维修（只读）
        vo.setPendingRepairs(repairService.getPendingRepairs());
        
        return vo;
    }

    @Override
    public DashboardVO getLogisticsDashboard() {
        DashboardVO vo = new DashboardVO();
        
        // 后勤员关注的统计数据
        // 待处理维修数
        vo.setPendingRepairCount(repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 0)));
        
        // 维修中床位数
        vo.setRepairBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 2)));
        
        // 库存预警数
        LambdaQueryWrapper<Inventory> warningWrapper = new LambdaQueryWrapper<>();
        warningWrapper.eq(Inventory::getRecordType, "stock");
        warningWrapper.apply("quantity <= warning_quantity");
        vo.setWarningInventoryCount(inventoryMapper.selectCount(warningWrapper));
        
        // 今日菜单
        vo.setTodayMenus(menuService.getTodayMenus());
        
        // 待处理维修列表
        vo.setPendingRepairs(repairService.getPendingRepairs());
        
        // 近期活动
        vo.setRecentActivities(activityService.getRecentActivities());
        
        return vo;
    }

    @Override
    public DashboardVO getReceptionDashboard() {
        DashboardVO vo = new DashboardVO();
        // 老人统计（使用聚合查询）
        vo.setElderCount(elderMapper.selectCount(new LambdaQueryWrapper<Elder>()));
        vo.setElderInCount(elderMapper.selectCount(new LambdaQueryWrapper<Elder>().eq(Elder::getStatus, 1)));

        // 床位统计（使用聚合查询）
        vo.setEmptyBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 0)));
        vo.setRepairBedCount(roomMapper.selectCount(new LambdaQueryWrapper<Room>().eq(Room::getStatus, 2)));

        // 维修统计（使用聚合查询）
        vo.setPendingRepairCount(repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 0)));

        // 账单统计（使用聚合查询）
        vo.setUnpaidBillCount(billMapper.selectCount(new LambdaQueryWrapper<Bill>().eq(Bill::getStatus, 0)));
        // 计算未缴金额
        LambdaQueryWrapper<Bill> unpaidWrapper = new LambdaQueryWrapper<>();
        unpaidWrapper.eq(Bill::getStatus, 0);
        List<Bill> unpaidBills = billMapper.selectList(unpaidWrapper);
        BigDecimal totalUnpaid = unpaidBills.stream()
                .map(Bill::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        vo.setUnpaidAmount(totalUnpaid);

        // 库存预警统计（使用聚合查询）
        LambdaQueryWrapper<Inventory> warningWrapper = new LambdaQueryWrapper<>();
        warningWrapper.eq(Inventory::getRecordType, "stock");
        warningWrapper.apply("quantity <= warning_quantity");
        vo.setWarningInventoryCount(inventoryMapper.selectCount(warningWrapper));

        // 今日体检数（使用聚合查询）
        LambdaQueryWrapper<HealthRecord> checkupWrapper = new LambdaQueryWrapper<>();
        checkupWrapper.eq(HealthRecord::getRecordType, "checkup");
        checkupWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayCheckupCount(healthRecordMapper.selectCount(checkupWrapper));

        // 今日用药数（使用聚合查询）
        LambdaQueryWrapper<HealthRecord> medicationWrapper = new LambdaQueryWrapper<>();
        medicationWrapper.eq(HealthRecord::getRecordType, "medication");
        medicationWrapper.eq(HealthRecord::getRecordDate, LocalDate.now());
        vo.setTodayMedicationCount(healthRecordMapper.selectCount(medicationWrapper));

        // 近期活动
        vo.setRecentActivities(activityService.getRecentActivities());

        // 待处理维修
        vo.setPendingRepairs(repairService.getPendingRepairs());

        // 今日菜单
        vo.setTodayMenus(menuService.getTodayMenus());

        return vo;
    }
}
