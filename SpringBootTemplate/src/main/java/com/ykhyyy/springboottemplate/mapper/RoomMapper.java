package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import org.apache.ibatis.annotations.Mapper;

/**
 * 房间Mapper
 */
@Mapper
public interface RoomMapper extends BaseMapper<Room> {
}
