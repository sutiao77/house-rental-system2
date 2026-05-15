package com.kmbeast.service;


import com.kmbeast.pojo.dto.RentApplyDto;
import com.kmbeast.pojo.entity.RentApply;
import com.kmbeast.pojo.vo.RentApplyVO;

import java.util.List;

public interface RentApplyService {
    List<RentApplyVO> listByUserId(Long userId);


    void agree(Long id);
    void create(RentApplyDto dto);
    List<RentApplyVO> listByLandlord(Long landlordId);
    void reject(Long id, String rejectReason);
}

