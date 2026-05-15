package com.kmbeast.pojo.dto;

import lombok.Data;

@Data
public class RentApplyDto {
    private Long orderId;
    private Long userId;
    private Long houseId;
    private Long landlordId;  // 添加这一行
    private String reason; // 前端字段名
}


