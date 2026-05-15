package com.kmbeast.service;

import com.kmbeast.pojo.dto.ModifyContractDTO;
import com.kmbeast.pojo.entity.RentalContract;
import com.kmbeast.pojo.vo.RentalContractVO;

import java.util.List;

public interface RentalContractService {
    void updateContractInfo(ModifyContractDTO dto);
    /**
     * 创建租房合同
     */
    void create(RentalContract contract);

    /**
     * 用户查询自己的租房合同
     */
    List<RentalContractVO> listByUserId(Long userId);

    /**
     * 房东查询自己的租房合同
     */
    List<RentalContractVO> listByLandlordId(Long landlordId);

    /**
     * 用户签署合同
     */
    void sign(Long id);

    RentalContractVO getByApplyId(Long applyId);

    void delete(Long id);

    void updateContractFile(Long id, String contractFile);

    void signWithInfo(Long id, String signerName);

    void signWithInfo(Long id, String signerName, String signatureFile);


}