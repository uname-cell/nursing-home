package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.RepairDTO;
import com.ykhyyy.springboottemplate.domain.dto.RepairQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import com.ykhyyy.springboottemplate.domain.entity.Repair;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.RepairVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.ElderMapper;
import com.ykhyyy.springboottemplate.mapper.RepairMapper;
import com.ykhyyy.springboottemplate.mapper.RoomMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.RepairService;
import com.ykhyyy.springboottemplate.utils.UserContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 维修记录服务实现
 */
@Service
public class RepairServiceImpl implements RepairService {

    @Autowired
    private RepairMapper repairMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ElderMapper elderMapper;
    @Override
    public IPage<RepairVO> pageList(RepairQueryDTO dto) {
        Page<Repair> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Repair> wrapper = new LambdaQueryWrapper<>();
        // 关键字搜索：设施名称、问题描述或房间号
        if (org.springframework.util.StringUtils.hasText(dto.getKeyword())) {
            String keyword = dto.getKeyword().trim();
            // 先查询匹配的房间ID
            List<Long> matchedRoomIds = roomMapper.selectList(new LambdaQueryWrapper<Room>()
                            .select(Room::getId)
                            .and(rw -> rw.like(Room::getRoomNo, keyword)
                                    .or().like(Room::getBedNo, keyword)))
                    .stream()
                    .map(Room::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            // 组合搜索条件：设施名称 OR 问题描述 OR 房间ID
            if (!matchedRoomIds.isEmpty()) {
                wrapper.and(w -> w.like(Repair::getFacility, keyword)
                        .or().like(Repair::getProblem, keyword)
                        .or().in(Repair::getRoomId, matchedRoomIds));
            } else {
                wrapper.and(w -> w.like(Repair::getFacility, keyword)
                        .or().like(Repair::getProblem, keyword));
            }
        }
        if (dto.getRoomId() != null) {
            wrapper.eq(Repair::getRoomId, dto.getRoomId());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Repair::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(Repair::getCreateTime);
        IPage<Repair> repairPage = repairMapper.selectPage(page, wrapper);
        return repairPage.convert(this::convertToVO);
    }

    @Override
    public List<RepairVO> getPendingRepairs() {
        LambdaQueryWrapper<Repair> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Repair::getStatus, 0, 1);
        wrapper.orderByAsc(Repair::getCreateTime);
        return repairMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public RepairVO getById(Long id) {
        Repair repair = repairMapper.selectById(id);
        if (repair == null) {
            throw new BusinessException("维修记录不存在");
        }
        return convertToVO(repair);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(RepairDTO dto) {
        // 验证房间存在
        if (dto.getRoomId() != null) {
            Room room = roomMapper.selectById(dto.getRoomId());
            if (room == null) {
                throw new BusinessException("房间不存在");
            }
        }
        Repair repair = new Repair();
        BeanUtils.copyProperties(dto, repair);
        //repair.setReporterId(UserContext.getCurrentUserId());
        repair.setStatus(0);
        repairMapper.insert(repair);
        // 更新房间状态为维修中（仅空床状态可改为维修中）
        if (dto.getRoomId() != null) {
            Room room = roomMapper.selectById(dto.getRoomId());
            if (room != null && room.getStatus() != null && room.getStatus() == 0) {
                room.setStatus(2);
                roomMapper.updateById(room);
            }
        }
    }

    @Override
    public void update(RepairDTO dto) {
        Repair repair = repairMapper.selectById(dto.getId());
        if (repair == null) {
            throw new BusinessException("维修记录不存在");
        }
        BeanUtils.copyProperties(dto, repair);
        repairMapper.updateById(repair);
    }

    @Override
    public void handle(Long id, String handleNote) {
        Repair repair = repairMapper.selectById(id);
        if (repair == null) {
            throw new BusinessException("维修记录不存在");
        }
        // 状态流转校验：只能接单待处理的维修
        if (repair.getStatus() == null || repair.getStatus() != 0) {
            throw new BusinessException("只能接单待处理的维修");
        }
        repair.setStatus(1);
        repair.setHandlerId(UserContext.getCurrentUserId());
        repair.setHandleNote(handleNote);
        repair.setHandleTime(LocalDateTime.now());
        repairMapper.updateById(repair);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void finish(Long id, String handleNote) {
        Repair repair = repairMapper.selectById(id);
        if (repair == null) {
            throw new BusinessException("维修记录不存在");
        }
        // 状态流转校验：只能完成处理中的维修
        if (repair.getStatus() == null || repair.getStatus() != 1) {
            throw new BusinessException("只能完成处理中的维修");
        }
        repair.setStatus(2);
        repair.setHandleNote(handleNote);
        repair.setFinishTime(LocalDateTime.now());
        repairMapper.updateById(repair);
        // 恢复房间状态
        if (repair.getRoomId() != null) {
            Room room = roomMapper.selectById(repair.getRoomId());
            if (room != null && room.getStatus() != null && room.getStatus() == 2) {
                room.setStatus(0);
                roomMapper.updateById(room);
            }
        }
    }

    @Override
    public void delete(Long id) {
        repairMapper.deleteById(id);
    }

    @Override
    public Map<String, Object> getStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        // 总维修次数
        Long totalCount = repairMapper.selectCount(new LambdaQueryWrapper<>());
        result.put("totalCount", totalCount);
        
        // 待处理数量
        Long pendingCount = repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 0));
        result.put("pendingCount", pendingCount);
        
        // 处理中数量
        Long processingCount = repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 1));
        result.put("processingCount", processingCount);
        
        // 已完成数量
        Long completedCount = repairMapper.selectCount(new LambdaQueryWrapper<Repair>().eq(Repair::getStatus, 2));
        result.put("completedCount", completedCount);
        
        // 按设施类型统计
        List<Repair> allRepairs = repairMapper.selectList(new LambdaQueryWrapper<>());
        Map<String, Long> facilityStats = allRepairs.stream()
                .filter(r -> r.getFacility() != null)
                .collect(Collectors.groupingBy(Repair::getFacility, Collectors.counting()));
        result.put("facilityStats", facilityStats);
        
        return result;
    }

    private RepairVO convertToVO(Repair repair) {
        RepairVO vo = new RepairVO();
        BeanUtils.copyProperties(repair, vo);
        vo.setStatusText(getStatusText(repair.getStatus()));
        // 查询房间信息
        if (repair.getRoomId() != null) {
            Room room = roomMapper.selectById(repair.getRoomId());
            if (room != null) {
                vo.setRoomNo(room.getRoomNo());
                vo.setBedNo(room.getBedNo());
                vo.setRoomInfo(room.getRoomNo() + "-" + room.getBedNo() + "床");
            }
        }
        // 查询报修人
        if (repair.getReporterId() != null) {
            Elder elder=elderMapper.selectById(repair.getReporterId());
           // User user = userMapper.selectById();
            if (elder != null) {
                vo.setReporterName(elder.getName());
            }
        }
        // 查询处理人
        if (repair.getHandlerId() != null) {
            User user = userMapper.selectById(repair.getHandlerId());
            if (user != null) {
                vo.setHandlerName(user.getNickname());
            }
        }
        return vo;
    }

    private String getStatusText(Integer status) {
        if (status == null) return "";
        switch (status) {
            case 0: return "待处理";
            case 1: return "处理中";
            case 2: return "已完成";
            default: return String.valueOf(status);
        }
    }

    @Override
    public List<RepairVO> getByRoomId(Long roomId) {
        LambdaQueryWrapper<Repair> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Repair::getRoomId, roomId);
        wrapper.orderByDesc(Repair::getCreateTime);
        return repairMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<RepairVO> getByReporterId(Long reporterId) {
        LambdaQueryWrapper<Repair> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Repair::getReporterId, reporterId);
        wrapper.orderByDesc(Repair::getCreateTime);
        return repairMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }
}
