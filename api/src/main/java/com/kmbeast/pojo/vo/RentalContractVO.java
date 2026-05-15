package com.kmbeast.pojo.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class RentalContractVO {
    private Long id;
    private Long applyId;
    private Long userId;
    private String userName;       // 用户名
    private Long landlordId;
    private Long houseId;
    private String houseName;      // 房源名
    private String contractFile;
    private String rentStartDate;  // 格式化后的日期
    private String rentEndDate;
    private BigDecimal monthlyRent;
    private BigDecimal deposit;
    private Integer status;
    private String createTime;

    private String signerName;
    private String signedAt;
    private String signatureFile;
}