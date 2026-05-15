package com.kmbeast.service.impl;

import com.kmbeast.mapper.RentalContractMapper;
import com.kmbeast.pojo.dto.ModifyContractDTO;
import com.kmbeast.pojo.entity.RentalContract;
import com.kmbeast.pojo.vo.RentalContractVO;
import com.kmbeast.service.RentalContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentalContractServiceImpl implements RentalContractService {


    @Autowired
    private RentalContractMapper rentalContractMapper;



    // RentalContractServiceImpl.java
    @Override
    public void updateContractInfo(ModifyContractDTO dto) {
        RentalContract rc = rentalContractMapper.getById(dto.getId());
        if (rc == null) throw new RuntimeException("合同不存在");
        int updated = rentalContractMapper.updateContractInfo(
                dto.getId(),
                dto.getContractFile(),
                dto.getRentStartDate(),
                dto.getRentEndDate(),
                dto.getNote(),
                dto.getStatus()
        );
        if (updated == 0) throw new RuntimeException("更新合同失败");
    }

    @Override
    public void create(RentalContract contract) {
        // 检查是否已存在该申请的合同
        RentalContract existing = rentalContractMapper.selectByApplyId(contract.getApplyId());
        if (existing != null) {
            throw new RuntimeException("该申请已创建过合同");
        }

        rentalContractMapper.insert(contract);
    }

    @Override
    public List<RentalContractVO> listByUserId(Long userId) {
        return rentalContractMapper.listByUserId(userId);
    }

    @Override
    public List<RentalContractVO> listByLandlordId(Long landlordId) {
        return rentalContractMapper.listByLandlordId(landlordId);
    }

    @Override
    public void sign(Long id) {
        int result = rentalContractMapper.sign(id);
        if (result == 0) {
            throw new RuntimeException("签署失败，合同不存在");
        }
    }

    @Override
    public RentalContractVO getByApplyId(Long applyId) {
        return rentalContractMapper.getByApplyId(applyId);
    }

    @Override
    public void delete(Long id) {
        // 可选：先查询合同是否存在
        RentalContract contract = rentalContractMapper.getById(id);
        if (contract == null) {
            throw new RuntimeException("合同不存在");
        }

        // 删除合同
        rentalContractMapper.deleteById(id);
    }

    @Override
    public void updateContractFile(Long id, String contractFile) {
        rentalContractMapper.updateContractFile(id, contractFile);
    }

    @Override
    public void signWithInfo(Long id, String signerName) {
        int result = rentalContractMapper.signWithInfo(id, signerName, null);
        if (result == 0) {
            throw new RuntimeException("签署失败，合同不存在");
        }
    }

    @Override
    public void signWithInfo(Long id, String signerName, String signatureFile) {
        int result = rentalContractMapper.signWithInfo(id, signerName, signatureFile);
        if (result == 0) {
            throw new RuntimeException("签署失败，合同不存在");
        }
    }


}