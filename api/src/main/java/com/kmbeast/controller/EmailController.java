package com.kmbeast.controller;

import com.kmbeast.pojo.dto.VerifyEmailDto;
import com.kmbeast.service.CaptchaService;
import com.kmbeast.service.impl.EmailServiceImpl;
import com.kmbeast.pojo.api.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 邮箱控制器
 * 提供邮箱验证码的发送和验证功能
 */
@RestController
@RequestMapping("/email")
public class EmailController {

    @Resource
    private CaptchaService captchaService;  // 验证码服务接口，用于生成和验证验证码

    @Resource
    private EmailServiceImpl emailService;  // 邮件服务实现类，用于发送邮件
    // 发送验证码到邮箱
    @GetMapping("/sendCode")
    public Result sendCode(@RequestParam String email) {
        // 生成验证码并发送到指定邮箱
        String code = captchaService.generateCode(email);
        emailService.sendCode(email, code);
        return Result.success("验证码已发送");
    }

    /**
     * 验证邮箱验证码
     * @param dto 包含邮箱和验证码的数据传输对象
     * @return 验证结果，成功或失败
     */
    @PostMapping("/verify")
    public Result verify(@RequestBody VerifyEmailDto dto) {
        // 验证邮箱和验证码是否匹配且未过期
        boolean ok = captchaService.verifyCode(dto.getEmail(), dto.getCode());
        return ok ? Result.success("验证成功") : Result.fail("验证码错误或已过期");
    }


}
