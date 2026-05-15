package com.kmbeast.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("rental_contract")
public class RentalContract {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long applyId;          // 租房申请ID

    private Long userId;           // 租客ID

    private Long landlordId;       // 房东ID

    private Long houseId;          // 房源ID

    private String contractFile;   // 合同文件路径

    private LocalDate rentStartDate;  // 租期开始日期

    private LocalDate rentEndDate;    // 租期结束日期

    private BigDecimal monthlyRent;   // 月租金

    private BigDecimal deposit;       // 押金

    private Integer status;        // 状态：0-待签署，1-已签署

    private LocalDateTime createTime;  // 创建时间

    private LocalDateTime updateTime;  // 更新时间
}