package com.kmbeast.pojo.vo;

import lombok.Data;

@Data
public class RentApplyVO {
    private Long id;
    private Long orderId;
    private Long userId;
    private String userName;      // 用户名
    private Long houseId;
    private String houseName;     // 房源名
    private Long landlordId;
    private String applyReason;
    private Integer status;
    private String createTime;
    // 新增：拒绝理由
    private String rejectReason;
}