package com.kmbeast.pojo.dto;

import lombok.Data;

@Data
public class SignContractDTO {

    /**
     * 合同ID（必填）
     */
    private Long id;

    /**
     * 签署人姓名（可选）
     */
    private String signerName;

    /**
     * 签名图片 base64 数据（data URL 格式，例: "data:image/png;base64,iVBORw0KG..."）
     */
    private String signature;
}
