package com.kmbeast.service.impl;

import com.kmbeast.service.CaptchaService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CaptchaServiceImpl implements CaptchaService {

    private final Map<String, String> codeStore = new HashMap<>();
    private final Map<String, Long> expireStore = new HashMap<>();

    private static final long EXPIRE = 5 * 60 * 1000; // 5分钟

    @Override
    public String generateCode(String email) {
        String code = String.valueOf((int)((Math.random() * 9 + 1) * 100000));
        codeStore.put(email, code);
        expireStore.put(email, System.currentTimeMillis() + EXPIRE);
        return code;
    }

    @Override
    public boolean verifyCode(String email, String code) {
        if (!codeStore.containsKey(email)) return false;

        if (System.currentTimeMillis() > expireStore.get(email)) {
            codeStore.remove(email);
            expireStore.remove(email);
            return false;
        }

        return code.equals(codeStore.get(email));
    }
}
