package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.RoomDTO;
import com.ykhyyy.springboottemplate.domain.dto.RoomQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.RoomVO;

import java.util.List;

/**
 * 房间服务接口
 */
public interface RoomService {

    /**
     * 分页查询房间
     */
    IPage<RoomVO> pageList(RoomQueryDTO dto);

    /**
     * 获取所有空床位列表
     */
    List<RoomVO> getEmptyBeds();

    /**
     * 根据ID获取房间
     */
    RoomVO getById(Long id);

    /**
     * 新增房间
     */
    void add(RoomDTO dto);

    /**
     * 更新房间
     */
    void update(RoomDTO dto);

    /**
     * 删除房间
     */
    void delete(Long id);

    /**
     * 更新房间状态
     */
    void updateStatus(Long id, Integer status);
}
