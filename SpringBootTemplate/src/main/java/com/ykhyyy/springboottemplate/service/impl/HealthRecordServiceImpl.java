package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordDTO;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import com.ykhyyy.springboottemplate.domain.entity.HealthRecord;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.CheckupStatsVO;
import com.ykhyyy.springboottemplate.domain.vo.HealthRecordVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import com.ykhyyy.springboottemplate.mapper.ElderMapper;
import com.ykhyyy.springboottemplate.mapper.HealthRecordMapper;
import com.ykhyyy.springboottemplate.mapper.RoomMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.HealthRecordService;
import com.ykhyyy.springboottemplate.utils.UserContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 健康记录服务实现
 */
@Service
public class HealthRecordServiceImpl implements HealthRecordService {

    @Autowired
    private HealthRecordMapper healthRecordMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public CheckupStatsVO getCheckupStats() {
        CheckupStatsVO stats = new CheckupStatsVO();
        LocalDate today = LocalDate.now();
        // 本周一
        LocalDate weekStart = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        
        // 体检总数（聚合查询）
        LambdaQueryWrapper<HealthRecord> totalWrapper = new LambdaQueryWrapper<>();
        totalWrapper.eq(HealthRecord::getRecordType, "checkup");
        stats.setTotalCount(healthRecordMapper.selectCount(totalWrapper));
        
        // 今日体检数（聚合查询）
        LambdaQueryWrapper<HealthRecord> todayWrapper = new LambdaQueryWrapper<>();
        todayWrapper.eq(HealthRecord::getRecordType, "checkup");
        todayWrapper.eq(HealthRecord::getRecordDate, today);
        stats.setTodayCount(healthRecordMapper.selectCount(todayWrapper));
        
        // 本周体检数（聚合查询）
        LambdaQueryWrapper<HealthRecord> weekWrapper = new LambdaQueryWrapper<>();
        weekWrapper.eq(HealthRecord::getRecordType, "checkup");
        weekWrapper.ge(HealthRecord::getRecordDate, weekStart);
        weekWrapper.le(HealthRecord::getRecordDate, today);
        stats.setWeekCount(healthRecordMapper.selectCount(weekWrapper));
        
        // 异常记录数（聚合查询）- 判断心率/血糖/体温是否异常
        LambdaQueryWrapper<HealthRecord> abnormalWrapper = new LambdaQueryWrapper<>();
        abnormalWrapper.eq(HealthRecord::getRecordType, "checkup");
        // 心率异常：<60 或 >100，血糖异常：<3.9 或 >6.1，体温异常：<36 或 >37.3
        abnormalWrapper.and(w -> w
            .lt(HealthRecord::getHeartRate, 60)
            .or().gt(HealthRecord::getHeartRate, 100)
            .or().lt(HealthRecord::getBloodSugar, new BigDecimal("3.9"))
            .or().gt(HealthRecord::getBloodSugar, new BigDecimal("6.1"))
            .or().lt(HealthRecord::getTemperature, new BigDecimal("36"))
            .or().gt(HealthRecord::getTemperature, new BigDecimal("37.3"))
        );
        stats.setAbnormalCount(healthRecordMapper.selectCount(abnormalWrapper));
        
        return stats;
    }

    @Override
    public IPage<HealthRecordVO> pageList(HealthRecordQueryDTO dto) {
        Page<HealthRecord> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<HealthRecord> wrapper = new LambdaQueryWrapper<>();
        if (dto.getElderId() != null) {
            wrapper.eq(HealthRecord::getElderId, dto.getElderId());
        }
        if (StringUtils.hasText(dto.getRecordType())) {
            wrapper.eq(HealthRecord::getRecordType, dto.getRecordType());
        }
        if (StringUtils.hasText(dto.getCareType())) {
            wrapper.eq(HealthRecord::getCareType, dto.getCareType());
        }
        if (StringUtils.hasText(dto.getStartDate())) {
            wrapper.ge(HealthRecord::getRecordDate, LocalDate.parse(dto.getStartDate()));
        }
        if (StringUtils.hasText(dto.getEndDate())) {
            wrapper.le(HealthRecord::getRecordDate, LocalDate.parse(dto.getEndDate()));
        }
        wrapper.orderByDesc(HealthRecord::getRecordDate);
        IPage<HealthRecord> recordPage = healthRecordMapper.selectPage(page, wrapper);
        return recordPage.convert(this::convertToVO);
    }

    @Override
    public List<HealthRecordVO> getCheckupList(Long elderId) {
        LambdaQueryWrapper<HealthRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HealthRecord::getElderId, elderId);
        wrapper.eq(HealthRecord::getRecordType, "checkup");
        wrapper.orderByDesc(HealthRecord::getRecordDate);
        return healthRecordMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<HealthRecordVO> getMedicationList(Long elderId) {
        LambdaQueryWrapper<HealthRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HealthRecord::getElderId, elderId);
        wrapper.eq(HealthRecord::getRecordType, "medication");
        wrapper.orderByDesc(HealthRecord::getRecordDate);
        return healthRecordMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<HealthRecordVO> getCareList(Long elderId) {
        LambdaQueryWrapper<HealthRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HealthRecord::getElderId, elderId);
        wrapper.eq(HealthRecord::getRecordType, "care");
        wrapper.orderByDesc(HealthRecord::getRecordDate);
        return healthRecordMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public HealthRecordVO getById(Long id) {
        HealthRecord record = healthRecordMapper.selectById(id);
        if (record == null) {
            throw new BusinessException("记录不存在");
        }
        return convertToVO(record);
    }

    @Override
    public void addCheckup(HealthRecordDTO dto) {
        // 验证老人存在且在住
        validateElder(dto.getElderId());
        // 校验体检数值范围
        if (dto.getHeartRate() != null && (dto.getHeartRate() < 40 || dto.getHeartRate() > 180)) {
            throw new BusinessException("心率范围应为40~180");
        }
        if (dto.getBloodSugar() != null && (dto.getBloodSugar().compareTo(new BigDecimal("2.0")) < 0 || dto.getBloodSugar().compareTo(new BigDecimal("30.0")) > 0)) {
            throw new BusinessException("血糖范围应为2.0~30.0");
        }
        if (dto.getTemperature() != null && (dto.getTemperature().compareTo(new BigDecimal("30.0")) < 0 || dto.getTemperature().compareTo(new BigDecimal("45.0")) > 0)) {
            throw new BusinessException("体温范围应为30.0~45.0");
        }
        if (dto.getWeight() != null && (dto.getWeight().compareTo(new BigDecimal("20")) < 0 || dto.getWeight().compareTo(new BigDecimal("300")) > 0)) {
            throw new BusinessException("体重范围应为20~300");
        }
        HealthRecord record = new HealthRecord();
        BeanUtils.copyProperties(dto, record);
        record.setRecordType("checkup");
        record.setRecordDate(LocalDate.now());
        record.setOperatorId(UserContext.getCurrentUserId());
        healthRecordMapper.insert(record);
    }

    @Override
    public void addMedication(HealthRecordDTO dto) {
        // 验证老人存在且在住
        validateElder(dto.getElderId());
        HealthRecord record = new HealthRecord();
        BeanUtils.copyProperties(dto, record);
        record.setRecordType("medication");
        record.setRecordDate(LocalDate.now());
        record.setOperatorId(UserContext.getCurrentUserId());
        healthRecordMapper.insert(record);
    }

    @Override
    public void addCare(HealthRecordDTO dto) {
        // 验证老人存在且在住
        validateElder(dto.getElderId());
        HealthRecord record = new HealthRecord();
        BeanUtils.copyProperties(dto, record);
        record.setRecordType("care");
        record.setRecordDate(LocalDate.now());
        record.setOperatorId(UserContext.getCurrentUserId());
        healthRecordMapper.insert(record);
    }

    /**
     * 验证老人存在且在住
     */
    private void validateElder(Long elderId) {
        if (elderId == null) {
            throw new BusinessException("请选择老人");
        }
        Elder elder = elderMapper.selectById(elderId);
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        if (elder.getStatus() == null || elder.getStatus() != 1) {
            throw new BusinessException("该老人已退住，无法添加健康记录");
        }
    }

    @Override
    public void update(HealthRecordDTO dto) {
        HealthRecord record = healthRecordMapper.selectById(dto.getId());
        if (record == null) {
            throw new BusinessException("记录不存在");
        }
        // 如果是体检记录，校验数值范围
        if ("checkup".equals(record.getRecordType())) {
            if (dto.getHeartRate() != null && (dto.getHeartRate() < 40 || dto.getHeartRate() > 180)) {
                throw new BusinessException("心率范围应为40~180");
            }
            if (dto.getBloodSugar() != null && (dto.getBloodSugar().compareTo(new BigDecimal("2.0")) < 0 || dto.getBloodSugar().compareTo(new BigDecimal("30.0")) > 0)) {
                throw new BusinessException("血糖范围应为2.0~30.0");
            }
            if (dto.getTemperature() != null && (dto.getTemperature().compareTo(new BigDecimal("30.0")) < 0 || dto.getTemperature().compareTo(new BigDecimal("45.0")) > 0)) {
                throw new BusinessException("体温范围应为30.0~45.0");
            }
            if (dto.getWeight() != null && (dto.getWeight().compareTo(new BigDecimal("20")) < 0 || dto.getWeight().compareTo(new BigDecimal("300")) > 0)) {
                throw new BusinessException("体重范围应为20~300");
            }
        }
        BeanUtils.copyProperties(dto, record);
        healthRecordMapper.updateById(record);
    }

    @Override
    public void delete(Long id) {
        healthRecordMapper.deleteById(id);
    }

    private HealthRecordVO convertToVO(HealthRecord record) {
        HealthRecordVO vo = new HealthRecordVO();
        BeanUtils.copyProperties(record, vo);
        vo.setRecordTypeText(getRecordTypeText(record.getRecordType()));
        vo.setCareTypeText(getCareTypeText(record.getCareType()));
        // 查询老人姓名和房间信息
        if (record.getElderId() != null) {
            Elder elder = elderMapper.selectById(record.getElderId());
            if (elder != null) {
                vo.setElderName(elder.getName());
                // 查询房间信息
                if (elder.getRoomId() != null) {
                    Room room = roomMapper.selectById(elder.getRoomId());
                    if (room != null) {
                        vo.setRoomInfo(room.getRoomNo() + "-" + room.getBedNo() + "床");
                    }
                }
            }
        }
        // 查询操作人
        if (record.getOperatorId() != null) {
            User user = userMapper.selectById(record.getOperatorId());
            if (user != null) {
                vo.setOperatorName(user.getNickname());
            }
        }
        return vo;
    }

    private String getRecordTypeText(String recordType) {
        if (recordType == null) return "";
        switch (recordType) {
            case "checkup": return "体检";
            case "medication": return "用药";
            case "care": return "护理";
            default: return recordType;
        }
    }

    private String getCareTypeText(String careType) {
        if (careType == null) return "";
        switch (careType) {
            case "daily": return "日常护理";
            case "special": return "特殊护理";
            case "rehab": return "康复护理";
            case "plan": return "护理计划";
            default: return careType;
        }
    }
}
