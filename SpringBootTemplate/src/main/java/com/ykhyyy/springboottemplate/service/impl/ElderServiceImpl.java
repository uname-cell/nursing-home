package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.ElderDTO;
import com.ykhyyy.springboottemplate.domain.dto.ElderQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Bill;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import com.ykhyyy.springboottemplate.domain.vo.ElderVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.BillMapper;
import com.ykhyyy.springboottemplate.mapper.ElderMapper;
import com.ykhyyy.springboottemplate.mapper.RoomMapper;
import com.ykhyyy.springboottemplate.service.ElderService;
import com.ykhyyy.springboottemplate.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 老人服务实现
 */
@Service
@Slf4j
public class ElderServiceImpl implements ElderService {

    private static final Map<String, String> CODE_CACHE = new ConcurrentHashMap<>();

    @Autowired
    private ElderMapper elderMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Autowired
    private BillMapper billMapper;

    @Override
    public IPage<ElderVO> pageList(ElderQueryDTO dto) {
        Page<Elder> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(Elder::getName, dto.getKeyword())
                    .or().like(Elder::getIdCard, dto.getKeyword())
                    .or().like(Elder::getPhone, dto.getKeyword()));
        }
        if (dto.getRoomId() != null) {
            wrapper.eq(Elder::getRoomId, dto.getRoomId());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Elder::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(Elder::getCreateTime);
        IPage<Elder> elderPage = elderMapper.selectPage(page, wrapper);
        return elderPage.convert(this::convertToVO);
    }

    @Override
    public List<ElderVO> getInElders() {
        LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Elder::getStatus, 1);
        wrapper.orderByAsc(Elder::getName);
        return elderMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public ElderVO getById(Long id) {
        Elder elder = elderMapper.selectById(id);
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        return convertToVO(elder);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void checkIn(ElderDTO dto) {
        // 1. 检查必填字段
        if (!StringUtils.hasText(dto.getName())) {
            throw new BusinessException("姓名不能为空");
        }
        if (!StringUtils.hasText(dto.getIdCard())) {
            throw new BusinessException("身份证号不能为空");
        }
        if (dto.getIdCard().length() != 18) {
            throw new BusinessException("身份证号必须是18位");
        }
        if (!StringUtils.hasText(dto.getPhone())) {
            throw new BusinessException("联系电话不能为空");
        }
        if (dto.getPhone().length() != 11) {
            throw new BusinessException("手机号必须是11位");
        }
        // 2. 检查房间是否可用
        Room room = roomMapper.selectById(dto.getRoomId());
        if (room == null) {
            throw new BusinessException("房间不存在");
        }
        if (room.getStatus() != 0) {
            throw new BusinessException("该床位不可用");
        }
        // 3. 校验身份证号唯一性
        if (StringUtils.hasText(dto.getIdCard())) {
            LambdaQueryWrapper<Elder> idCardWrapper = new LambdaQueryWrapper<>();
            idCardWrapper.eq(Elder::getIdCard, dto.getIdCard());
            if (elderMapper.selectCount(idCardWrapper) > 0) {
                throw new BusinessException("身份证号已存在");
            }
        }
        // 4. 新增老人
        Elder elder = new Elder();
        BeanUtils.copyProperties(dto, elder);
        elder.setStatus(1);
        elder.setCheckInDate(LocalDate.now());
        elderMapper.insert(elder);
        // 5. 更新房间状态为入住
        room.setStatus(1);
        roomMapper.updateById(room);
    }

    @Override
    public void update(ElderDTO dto) {
        Elder elder = elderMapper.selectById(dto.getId());
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        if (!StringUtils.hasText(dto.getName())) {
            throw new BusinessException("姓名不能为空");
        }
        if (StringUtils.hasText(dto.getIdCard())) {
            if (dto.getIdCard().length() != 18) {
                throw new BusinessException("身份证号必须是18位");
            }
            LambdaQueryWrapper<Elder> idCardWrapper = new LambdaQueryWrapper<>();
            idCardWrapper.eq(Elder::getIdCard, dto.getIdCard());
            idCardWrapper.ne(Elder::getId, dto.getId());
            if (elderMapper.selectCount(idCardWrapper) > 0) {
                throw new BusinessException("身份证号已存在");
            }
        }
        if (StringUtils.hasText(dto.getPhone())) {
            if (dto.getPhone().length() != 11) {
                throw new BusinessException("手机号必须是11位");
            }
        }
        BeanUtils.copyProperties(dto, elder);
        elderMapper.updateById(elder);
    }

    @Override
    public void updateHealth(ElderDTO dto) {
        Elder elder = elderMapper.selectById(dto.getId());
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        if (dto.getMedicalHistory() != null) {
            elder.setMedicalHistory(dto.getMedicalHistory());
        }
        if (dto.getAllergy() != null) {
            elder.setAllergy(dto.getAllergy());
        }
        if (dto.getDietaryTaboo() != null) {
            elder.setDietaryTaboo(dto.getDietaryTaboo());
        }
        if (dto.getHealthNote() != null) {
            elder.setHealthNote(dto.getHealthNote());
        }
        elderMapper.updateById(elder);
        log.info("更新老人健康信息：老人ID={}, 病史={}, 过敏={}, 饮食禁忌={}, 健康备注={}", 
            dto.getId(), dto.getMedicalHistory(), dto.getAllergy(), dto.getDietaryTaboo(), dto.getHealthNote());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void checkOut(Long id) {
        Elder elder = elderMapper.selectById(id);
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        if (elder.getStatus() == null || elder.getStatus() == 0) {
            throw new BusinessException("老人已退住");
        }
        // 检查是否有未缴账单
        LambdaQueryWrapper<Bill> billWrapper = new LambdaQueryWrapper<>();
        billWrapper.eq(Bill::getElderId, id).eq(Bill::getStatus, 0);
        Long unpaidCount = billMapper.selectCount(billWrapper);
        if (unpaidCount > 0) {
            throw new BusinessException("该老人有" + unpaidCount + "笔未缴费账单，请先结清费用");
        }
        // 更新老人状态
        elder.setStatus(0);
        elder.setCheckOutDate(LocalDate.now());
        elderMapper.updateById(elder);
        // 释放床位
        if (elder.getRoomId() != null) {
            Room room = roomMapper.selectById(elder.getRoomId());
            if (room != null) {
                room.setStatus(0);
                roomMapper.updateById(room);
                log.info("老人退住，释放床位：房间ID={}, 房间号={}", room.getId(), room.getRoomNo());
            } else {
                log.warn("老人退住，释放床位失败：房间不存在，房间ID={}", elder.getRoomId());
            }
        } else {
            log.warn("老人退住，释放床位失败：老人roomId为空，老人ID={}", id);
        }
    }

    @Override
    public void delete(Long id) {
        Elder elder = elderMapper.selectById(id);
        if (elder != null && elder.getStatus() != null && elder.getStatus() == 1) {
            throw new BusinessException("在住老人无法删除，请先办理退住");
        }
        elderMapper.deleteById(id);
    }

    private ElderVO convertToVO(Elder elder) {
        ElderVO vo = new ElderVO();
        BeanUtils.copyProperties(elder, vo);
        vo.setGenderText(elder.getGender() != null && elder.getGender() == 1 ? "男" : "女");
        vo.setStatusText(elder.getStatus() != null && elder.getStatus() == 1 ? "在住" : "已退住");
        // 查询房间信息
        if (elder.getRoomId() != null) {
            Room room = roomMapper.selectById(elder.getRoomId());
            if (room != null) {
                vo.setRoomNo(room.getRoomNo());
                vo.setBedNo(room.getBedNo());
                vo.setRoomInfo(room.getRoomNo() + "-" + room.getBedNo() + "床");
            }
        }
        return vo;
    }

    @Override
    public Result<String> sendSmsCode(String idCard, String phone) {
        return verifyAndSendCode(idCard, phone);
    }

    @Override
    public Result<String> verifyAndSendCode(String idCard, String phone) {
        if (idCard == null || idCard.length() < 15) {
            return Result.error("身份证号格式不正确");
        }
        if (phone == null || !phone.matches("^1\\d{10}$")) {
            return Result.error("手机号格式不正确");
        }
        LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Elder::getIdCard, idCard).eq(Elder::getPhone, phone);
        Elder elder = elderMapper.selectOne(wrapper);
        if (elder == null) {
            return Result.error("身份证号与手机号不匹配");
        }
        int code = (int) ((Math.random() * 9 + 1) * 100000);
        String cacheKey = idCard + "_" + phone;
        CODE_CACHE.put(cacheKey, String.valueOf(code));
        log.info("验证码：{}，手机号：{}", code, phone);
        Result<String> result = Result.success();
        result.setData(String.valueOf(code));
        return result;
    }

    @Override
    public Result<ElderVO> elderLogin(String idCard, String phone, String code) {
        if (idCard == null || idCard.length() < 15) {
            return Result.error("身份证号格式不正确");
        }
        if (phone == null || !phone.matches("^1\\d{10}$")) {
            return Result.error("手机号格式不正确");
        }
        if (code == null || code.length() != 6) {
            return Result.error("验证码格式不正确");
        }
        String cacheKey = idCard + "_" + phone;
        String cachedCode = CODE_CACHE.get(cacheKey);
        if (cachedCode == null || !cachedCode.equals(code)) {
            return Result.error("验证码错误");
        }
        CODE_CACHE.remove(cacheKey);
        LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Elder::getIdCard, idCard)
                .eq(Elder::getPhone, phone);
        Elder elder = elderMapper.selectOne(wrapper);
        if (elder == null) {
            return Result.error("未找到该老人信息");
        }
        ElderVO vo = convertToVO(elder);
        return Result.success(vo);
    }
}
