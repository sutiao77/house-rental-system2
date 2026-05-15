package com.kmbeast.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户登录参数Dto类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginDto {
    private String account; // 账号
    private String password; // 密码

    // ----------- 极验 V4 必需字段 -----------
    private String lot_number;
    private String captcha_output;
    private String pass_token;
    private String gen_time;


}
