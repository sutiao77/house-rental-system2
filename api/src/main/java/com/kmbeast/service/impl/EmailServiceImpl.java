package com.kmbeast.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
@Service
public class EmailServiceImpl {
    @Resource
    private JavaMailSender mailSender;

    public void sendCode(String toEmail, String code) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("2576461797@qq.com"); // 发件邮箱
        message.setTo(toEmail);
        message.setSubject("【智慧租赁平台】您的专属验证码");
        message.setText(
                "尊敬的用户您好：\n\n" +
                        "您正在使用智慧租赁平台进行相关操作。\n\n\n" +
                        "本次的验证码为：" + code + "\n\n\n" +
                        "验证码有效期为 5 分钟，请尽快完成验证。\n\n" +
                        "如果这不是您本人发起的请求，请忽略此邮件，或及时修改账户密码以保障安全。\n" +
                        "为了保护您的账户安全，请务必不要向他人泄露验证码。\n\n" +
                        "智慧租赁平台 · 安心租住每一天"
        );

        mailSender.send(message);
    }

}
