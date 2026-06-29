package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.RoomDTO;
import com.ykhyyy.springboottemplate.domain.dto.RoomQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import com.ykhyyy.springboottemplate.domain.vo.RoomVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.ElderMapper;
import com.ykhyyy.springboottemplate.mapper.RoomMapper;
import com.ykhyyy.springboottemplate.service.RoomService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 房间服务实现
 */
@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Override
    public IPage<RoomVO> pageList(RoomQueryDTO dto) {
        Page<Room> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Room> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getRoomNo())) {
            wrapper.like(Room::getRoomNo, dto.getRoomNo());
        }
        if (dto.getFloor() != null) {
            wrapper.eq(Room::getFloor, dto.getFloor());
        }
        if (StringUtils.hasText(dto.getRoomType())) {
            wrapper.eq(Room::getRoomType, dto.getRoomType());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Room::getStatus, dto.getStatus());
        }
        wrapper.orderByAsc(Room::getRoomNo).orderByAsc(Room::getBedNo);
        IPage<Room> roomPage = roomMapper.selectPage(page, wrapper);
        return roomPage.convert(this::convertToVO);
    }

    @Override
    public List<RoomVO> getEmptyBeds() {
        LambdaQueryWrapper<Room> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Room::getStatus, 0);
        wrapper.orderByAsc(Room::getRoomNo).orderByAsc(Room::getBedNo);
        return roomMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public RoomVO getById(Long id) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new BusinessException("房间不存在");
        }
        return convertToVO(room);
    }

    @Override
    public void add(RoomDTO dto) {
        if (!StringUtils.hasText(dto.getRoomNo())) {
            throw new BusinessException("房间号不能为空");
        }
        if (!StringUtils.hasText(dto.getRoomType())) {
            throw new BusinessException("房间类型不能为空");
        }
        if (dto.getBedNo() == null) {
            throw new BusinessException("床位号不能为空");
        }
        if ("single".equals(dto.getRoomType())) {
            if (!"1".equals(dto.getBedNo())) {
                throw new BusinessException("单人间的床位号只能是1");
            }
        } else if ("double".equals(dto.getRoomType())) {
            if (!"1".equals(dto.getBedNo()) && !"2".equals(dto.getBedNo())) {
                throw new BusinessException("双人间的床位号只能是1或2");
            }
        } else if ("multi".equals(dto.getRoomType())) {
            if (!"1".equals(dto.getBedNo()) && !"2".equals(dto.getBedNo()) && !"3".equals(dto.getBedNo()) && !"4".equals(dto.getBedNo())) {
                throw new BusinessException("多人间的床位号只能是1、2、3、4");
            }
        }
        LambdaQueryWrapper<Room> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Room::getRoomNo, dto.getRoomNo());
        List<Room> existingRooms = roomMapper.selectList(wrapper);
        if (!existingRooms.isEmpty()) {
            String existingType = existingRooms.get(0).getRoomType();
            int existingCount = existingRooms.size();
            if ("single".equals(dto.getRoomType())) {
                throw new BusinessException("单人间房间号必须唯一，该房间号已存在");
            }
            if ("double".equals(dto.getRoomType())) {
                if ("single".equals(existingType)) {
                    throw new BusinessException("该房间号已是单人间类型，无法创建双人间");
                }
                if ("multi".equals(existingType)) {
                    throw new BusinessException("该房间号已是多人间类型，无法创建双人间");
                }
                if (existingCount >= 2) {
                    throw new BusinessException("双人间该房间号最多存在2个床位");
                }
                boolean bedNoExists = existingRooms.stream().anyMatch(r -> r.getBedNo() != null && r.getBedNo().equals(dto.getBedNo()));
                if (bedNoExists) {
                    throw new BusinessException("该床位号已存在");
                }
            }
            if ("multi".equals(dto.getRoomType())) {
                if ("single".equals(existingType)) {
                    throw new BusinessException("该房间号已是单人间类型，无法创建多人间");
                }
                if ("double".equals(existingType)) {
                    throw new BusinessException("该房间号已是双人间类型，无法创建多人间");
                }
                if (existingCount >= 4) {
                    throw new BusinessException("多人间该房间号最多存在4个床位");
                }
                boolean bedNoExists = existingRooms.stream().anyMatch(r -> r.getBedNo() != null && r.getBedNo().equals(dto.getBedNo()));
                if (bedNoExists) {
                    throw new BusinessException("该床位号已存在");
                }
            }
        }
        Room room = new Room();
        BeanUtils.copyProperties(dto, room);
        room.setStatus(0);
        roomMapper.insert(room);
    }

    @Override
    public void update(RoomDTO dto) {
        Room room = roomMapper.selectById(dto.getId());
        if (room == null) {
            throw new BusinessException("房间不存在");
        }
        BeanUtils.copyProperties(dto, room);
        roomMapper.updateById(room);
    }

    @Override
    public void delete(Long id) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new BusinessException("床位不存在");
        }
        // 前置检查：床位必须为空床
        if (room.getStatus() == null || room.getStatus() != 0) {
            if (room.getStatus() != null && room.getStatus() == 1) {
                throw new BusinessException("床位有老人入住，无法删除");
            } else {
                throw new BusinessException("床位维修中，无法删除");
            }
        }
        roomMapper.deleteById(id);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        Room room = roomMapper.selectById(id);
        if (room == null) {
            throw new BusinessException("房间不存在");
        }
        // 状态流转校验：入住状态不允许手动更改
        if (room.getStatus() != null && room.getStatus() == 1) {
            throw new BusinessException("床位有老人入住，请先办理退住");
        }
        // 只允许空床和维修中之间切换
        if (status != 0 && status != 2) {
            throw new BusinessException("无效的状态值");
        }
        room.setStatus(status);
        roomMapper.updateById(room);
    }

    private RoomVO convertToVO(Room room) {
        RoomVO vo = new RoomVO();
        BeanUtils.copyProperties(room, vo);
        vo.setRoomTypeText(getRoomTypeText(room.getRoomType()));
        vo.setStatusText(getStatusText(room.getStatus()));
        // 查询入住老人
        if (room.getStatus() != null && room.getStatus() == 1) {
            LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Elder::getRoomId, room.getId()).eq(Elder::getStatus, 1);
            Elder elder = elderMapper.selectOne(wrapper);
            if (elder != null) {
                vo.setElderName(elder.getName());
            }
        }
        return vo;
    }

    private String getRoomTypeText(String roomType) {
        if (roomType == null) return "";
        switch (roomType) {
            case "single": return "单人间";
            case "double": return "双人间";
            case "multi": return "多人间";
            default: return roomType;
        }
    }

    private String getStatusText(Integer status) {
        if (status == null) return "";
        switch (status) {
            case 0: return "空床";
            case 1: return "入住";
            case 2: return "维修中";
            default: return String.valueOf(status);
        }
    }
}
