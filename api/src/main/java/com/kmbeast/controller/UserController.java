package com.kmbeast.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kmbeast.aop.Pager;
import com.kmbeast.pojo.api.Result;
import com.kmbeast.pojo.dto.*;
import com.kmbeast.pojo.entity.User;
import com.kmbeast.pojo.vo.ChartVO;
import com.kmbeast.pojo.vo.UserVO;
import com.kmbeast.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.*;


@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    private final String GEETEST_ID = "1659333d0a76918ea7e6a865c34db677";
    private final String GEETEST_KEY = "83b8b499b369698bc9794cf221c9f7ba";

    @Resource
    private RestTemplate restTemplate;

    @PostMapping("/login")
    public Result<Object> login(@RequestBody Map<String, Object> params) {
        String lotNumber = (String) params.get("lot_number");
        String captchaOutput = (String) params.get("captcha_output");
        String passToken = (String) params.get("pass_token");
        String genTime = (String) params.get("gen_time");

        // 滑块验证
        if (!verifyCaptchaV4(lotNumber, captchaOutput, passToken, genTime)) {
            return Result.fail("滑块验证失败");
        }

        // 登录
        UserLoginDto dto = new UserLoginDto();
        dto.setAccount((String) params.get("account"));
        dto.setPassword((String) params.get("password"));
        return userService.login(dto);
    }

    private boolean verifyCaptchaV4(String lotNumber, String captchaOutput, String passToken, String genTime) {
        try {
            String url = "http://gcaptcha4.geetest.com/validate";
            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("captcha_id", GEETEST_ID);
            body.add("private_key", GEETEST_KEY);
            body.add("lot_number", lotNumber);
            body.add("captcha_output", captchaOutput);
            body.add("pass_token", passToken);
            body.add("gen_time", genTime);

            // 直接拿 String
            String res = restTemplate.postForEntity(url, body, String.class).getBody();

            // 用 Jackson 转 Map
            Map<String, Object> map = new ObjectMapper().readValue(res, Map.class);

            return "success".equals(map.get("result"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }



    /**
     * token校验
     */
    @GetMapping(value = "/auth")
    @ResponseBody
    public Result<UserVO> auth() {
        return userService.auth();
    }


    /**
     * 通过ID查询用户信息
     *
     * @param id 用户ID
     * @return Result<UserVO>
     */
    @GetMapping(value = "/getById/{id}")
    @ResponseBody
    public Result<UserVO> getById(@PathVariable Integer id) {
        return userService.getById(id);
    }


    /**
     * 用户注册
     *
     * @param userRegisterDTO 注册入参
     * @return Result<String> 响应结果
     */
    @PostMapping(value = "/register")
    @ResponseBody
    public Result<String> register(@RequestBody UserRegisterDto userRegisterDTO) {
        return userService.register(userRegisterDTO);
    }

    /**
     * 后台新增用户
     *
     * @param userRegisterDTO 注册入参
     * @return Result<String> 响应结果
     */
    @PostMapping(value = "/save")
    @ResponseBody
    public Result<String> save(@RequestBody UserRegisterDto userRegisterDTO) {
        return userService.save(userRegisterDTO);
    }

    /**
     * 用户信息修改
     *
     * @param userUpdateDTO 修改信息入参
     * @return Result<String> 响应结果
     */

    @PutMapping(value = "/update")
    @ResponseBody
    public Result<UserVO> update(@RequestBody UserUpdateDto userUpdateDTO) {
        return userService.update(userUpdateDTO);
    }

    /**
     * 后台用户信息修改
     *
     * @param user 信息实体
     * @return Result<String> 响应结果
     */
    @PutMapping(value = "/backUpdate")
    @ResponseBody
    public Result<String> backUpdate(@RequestBody User user) {
        return userService.backUpdate(user);
    }

    /**
     * 用户修改密码
     *
     * @param userUpdatePasswordDto 修改信息入参
     * @return Result<String> 响应结果
     */
    @PutMapping(value = "/updatePassword")
    @ResponseBody
    public Result<String> updatePassword(@RequestBody UserUpdatePasswordDto userUpdatePasswordDto) {
        return userService.updatePassword(userUpdatePasswordDto);
    }

    /**
     * 通过ID删除用户信息
     */
    @DeleteMapping(value = "/{id}")
    @ResponseBody
    public Result<String> deleteById(@PathVariable Integer id) {
        return userService.deleteById(id);
    }

    /**
     * 查询用户数据
     *
     * @param userQueryDto 查询参数
     * @return Result<List < User>> 响应结果
     */
    @Pager
    @PostMapping(value = "/query")
    @ResponseBody
    public Result<List<User>> query(@RequestBody UserQueryDto userQueryDto) {
        return userService.query(userQueryDto);
    }

}

