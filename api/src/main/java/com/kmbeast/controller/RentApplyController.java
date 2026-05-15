package com.kmbeast.controller;

import com.kmbeast.pojo.dto.RentApplyDto;
import com.kmbeast.pojo.entity.RentApply;
import com.kmbeast.pojo.vo.RentApplyVO;
import com.kmbeast.service.RentApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 租房申请控制器
 * 提供租房申请相关的HTTP接口
 */
@RestController
@RequestMapping("/rent-apply")
public class RentApplyController {

    @Autowired
    private RentApplyService rentApplyService; // 注入租房申请服务



    /**
     * 创建租房申请
     * @param dto 租房申请数据传输对象
     * @return ResponseEntity 返回操作结果
     */
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody RentApplyDto dto) {

        try {
            rentApplyService.create(dto);
            return ResponseEntity.ok("申请提交成功");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    /**
     * 房东查询租房申请列表
     * @param landlordId 房东ID
     * @return ResponseEntity 返回租房申请列表
     */
    @GetMapping("/landlord/list")
    public ResponseEntity<List<RentApplyVO>> landlordList(@RequestParam Long landlordId) {

        return ResponseEntity.ok(rentApplyService.listByLandlord(landlordId));
    }
    /**
     * 同意租房申请
     * @param params 包含申请ID的参数
     * @return ResponseEntity 返回操作结果
     */
    @PutMapping("/agree")
    public ResponseEntity<?> agree(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        rentApplyService.agree(id);
        return ResponseEntity.ok("已同意");
    }

    /**
     * 用户查询自己的租房申请列表
     * @param userId 用户ID
     * @return ResponseEntity 返回租房申请列表
     */
    @GetMapping("/user/list")
    public ResponseEntity<List<RentApplyVO>> userList(@RequestParam Long userId) {
        List<RentApplyVO> list = rentApplyService.listByUserId(userId);
        return ResponseEntity.ok(list);
    }

    /**
     * 拒绝租房申请
     * @param params 包含申请ID和拒绝原因的参数
     * @return ResponseEntity 返回操作结果
     */
    @PutMapping("/reject")
    public ResponseEntity<?> reject(@RequestBody Map<String, Object> params) {
        try {
            Long id = Long.valueOf(params.get("id").toString());
            String rejectReason = params.get("rejectReason") == null ? "" : params.get("rejectReason").toString();
            rentApplyService.reject(id, rejectReason);

            HashMap<String, Object> body = new HashMap<>();
            body.put("code", 200);
            body.put("data", null);
            body.put("message", "已拒绝");
            return ResponseEntity.ok(body);
        } catch (Exception e) {
            HashMap<String, Object> err = new HashMap<>();
            err.put("code", 400);
            err.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(err);
        }
    }

}
