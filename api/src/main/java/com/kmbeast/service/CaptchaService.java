package com.kmbeast.service;

public interface CaptchaService {
    String generateCode(String email);
    boolean verifyCode(String email, String code);
}
