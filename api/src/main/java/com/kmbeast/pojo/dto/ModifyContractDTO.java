package com.kmbeast.pojo.dto;

import lombok.Data;

@Data
public class ModifyContractDTO {
    private Long id;
    private String contractFile;     // 可选：更新合同文件
    private String rentStartDate;    // 可选：yyyy-MM-dd
    private String rentEndDate;      // 可选：yyyy-MM-dd
    private String note;             // 可选：备注/结束原因
    private Integer status;          // 可选：更新状态（例如 3 表示提前结束）
}