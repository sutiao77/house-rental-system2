package com.kmbeast.pojo.dto;

/**
 * 邮箱验证数据传输对象(DTO)
 * 用于封装邮箱验证相关的数据，包括邮箱地址和验证码
 */
public class VerifyEmailDto {
    // 邮箱地址
    private String email;
    // 验证码
    private String code;

    // getter & setter 方法
    /**
     * 获取邮箱地址
     * @return 邮箱地址字符串
     */
    public String getEmail() { return email; }
    /**
     * 设置邮箱地址
     * @param email 要设置的邮箱地址字符串
     */
    public void setEmail(String email) { this.email = email; }
    /**
     * 获取验证码
     * @return 验证码字符串
     */
    public String getCode() { return code; }
    /**
     * 设置验证码
     * @param code 要设置的验证码字符串
     */
    public void setCode(String code) { this.code = code; }
}
