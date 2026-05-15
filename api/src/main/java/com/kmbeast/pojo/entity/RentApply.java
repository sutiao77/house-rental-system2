package com.kmbeast.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RentApply {
    private Long id;
    private Long orderId;
    private Long userId;
    private Long houseId;
    private Long landlordId;
    private String applyReason; // 对应数据库字段名
    private Integer status; // 0-待处理,1-通过,2-拒绝
    private LocalDateTime createTime;

}


