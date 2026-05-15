package com.kmbeast.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

/**
 * 用户密码更新数据传输对象(DTO)
 * 用于在前后端之间传递用户密码更新的相关信息
 * 使用了Lombok注解自动生成getter、setter、toString等方法
 */
@Data
@AllArgsConstructor
public class UserUpdatePasswordDto {
    /**
     * 用户的旧密码
     * 用于验证用户身份
     */
    private String oldPassword;
    /**
     * 用户设置的新密码
     * 需要符合系统密码复杂度要求
     */
    private String newPassword;
    /**
     * 用户再次输入的新密码
     * 用于确认新密码输入的一致性
     */
    private String againPassword;
}
