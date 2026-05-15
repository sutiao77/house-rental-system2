package com.kmbeast.service.impl;

import com.kmbeast.mapper.LandlordMapper;
import com.kmbeast.mapper.RentApplyMapper;
import com.kmbeast.pojo.dto.RentApplyDto;
import com.kmbeast.pojo.entity.RentApply;
import com.kmbeast.pojo.vo.RentApplyVO;
import com.kmbeast.service.RentApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentApplyServiceImpl implements RentApplyService {

    @Autowired
    private RentApplyMapper rentApplyMapper;

    @Autowired
    private LandlordMapper landlordMapper;

    @Override
    public List<RentApplyVO> listByUserId(Long userId) {
        return rentApplyMapper.listByUserId(userId);
    }

    @Override
    public void agree(Long id) {
        rentApplyMapper.agree(id);
    }

    @Override
    public void create(RentApplyDto dto) {

        int count = rentApplyMapper.countByUserAndHouse(dto.getUserId(), dto.getHouseId());
        if (count > 0) {
            throw new RuntimeException("您已经申请过该房源，请等待处理！");
        }

        RentApply rentApply = new RentApply();
        rentApply.setOrderId(dto.getOrderId());
        rentApply.setUserId(dto.getUserId());
        rentApply.setHouseId(dto.getHouseId());


        rentApply.setLandlordId(dto.getLandlordId());

        rentApply.setApplyReason(dto.getReason());
        rentApply.setStatus(0);

        rentApplyMapper.insert(rentApply);
    }

    @Override
    public List<RentApplyVO> listByLandlord(Long landlordId) {
        return rentApplyMapper.listByLandlordId(landlordId);
    }

    @Override
    public void reject(Long id, String rejectReason) {
        rentApplyMapper.reject(id, rejectReason);
    }


}
