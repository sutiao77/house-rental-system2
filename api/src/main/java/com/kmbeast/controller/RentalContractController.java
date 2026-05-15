package com.kmbeast.controller;

import com.kmbeast.pojo.api.Result;
import com.kmbeast.pojo.dto.ModifyContractDTO;
import com.kmbeast.pojo.dto.SignContractDTO;
import com.kmbeast.pojo.entity.RentalContract;
import com.kmbeast.pojo.vo.RentalContractVO;
import com.kmbeast.service.RentalContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.kmbeast.pojo.dto.SignContractDTO;
import org.springframework.beans.factory.annotation.Value;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;
import java.util.UUID;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.*;

@RestController
@RequestMapping("/rental-contract")
public class RentalContractController {

    @Autowired
    private RentalContractService rentalContractService;

    @Value("${file.upload.path:D:/uploads/signatures/}")
    private String signatureUploadPath;

    /**
     * 创建租房合同
     */
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody RentalContract contract) {
        try {
            rentalContractService.create(contract);
            return ResponseEntity.ok("合同创建成功");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * 用户查询自己的租房合同
     */
    @GetMapping("/user/list")
    public ResponseEntity<List<RentalContractVO>> userList(@RequestParam Long userId) {
        return ResponseEntity.ok(rentalContractService.listByUserId(userId));
    }

    /**
     * 房东查询自己的租房合同
     */
    @GetMapping("/landlord/list")
    public ResponseEntity<List<RentalContractVO>> landlordList(@RequestParam Long landlordId) {
        return ResponseEntity.ok(rentalContractService.listByLandlordId(landlordId));
    }

    /**
     * 用户签署合同
     */
    // 替换或新增 sign 接口
    @PutMapping("/sign")
    public Result<Void> sign(@RequestBody SignContractDTO dto) {
        if (dto.getId() == null) {
            return Result.error("合同ID不能为空");
        }

        String signatureFilePath = null;
        if (dto.getSignature() != null && !dto.getSignature().isEmpty()) {
            try {
                signatureFilePath = saveSignatureImage(dto.getSignature());
            } catch (Exception e) {
                e.printStackTrace();
                return Result.error("签名图片保存失败: " + e.getMessage());
            }
        }

        rentalContractService.signWithInfo(dto.getId(), dto.getSignerName(), signatureFilePath);
        return Result.success();
    }
    /**
     * 根据申请ID查询合同
     */
    @GetMapping("/getByApplyId")
    public ResponseEntity<RentalContractVO> getByApplyId(@RequestParam Long applyId) {
        RentalContractVO contract = rentalContractService.getByApplyId(applyId);
        if (contract == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(contract);
    }

    /**
     * 删除租房合同
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            rentalContractService.delete(id);
            return ResponseEntity.ok("删除成功");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody Map<String, Object> params) {
        try {
            if (params == null || params.get("id") == null) {
                return ResponseEntity.badRequest().body("合同ID不能为空");
            }

            Long id = Long.valueOf(params.get("id").toString());
            String contractFile = params.get("contractFile") != null ? params.get("contractFile").toString() : null;
            String rentStartDate = params.get("rentStartDate") != null ? params.get("rentStartDate").toString() : null;
            String rentEndDate = params.get("rentEndDate") != null ? params.get("rentEndDate").toString() : null;
            String note = params.get("note") != null ? params.get("note").toString() : null;
            Integer status = null;
            if (params.get("status") != null) {
                status = Integer.valueOf(params.get("status").toString());
            }

            // 如果后端已有统一方法 updateContractInfo(ModifyContractDTO) 请调用它
            // 否则调用现有的 updateContractFile 并在 mapper 中补充 rentStartDate/rentEndDate/note/status 的更新逻辑。
            ModifyContractDTO dto = new ModifyContractDTO();
            dto.setId(id);
            dto.setContractFile(contractFile);
            dto.setRentStartDate(rentStartDate);
            dto.setRentEndDate(rentEndDate);
            dto.setNote(note);
            dto.setStatus(status);

            rentalContractService.updateContractInfo(dto); // 请在 Service 中实现此方法（见下）
            return ResponseEntity.ok("合同更新成功");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(500).body("服务器错误");
        }
    }

    /**
     * 保存 base64 签名图片到服务器文件系统
     *
     * @param base64Data 前端传来的 data URL (data:image/png;base64,xxxxx)
     * @return 保存后的文件相对路径
     */
    private String saveSignatureImage(String base64Data) throws Exception {
        // 1. 去掉 data:image/png;base64, 前缀
        String base64String = base64Data;
        if (base64Data.contains(",")) {
            base64String = base64Data.split(",")[1];
        }

        // 2. Base64 解码
        byte[] imageBytes = Base64.getDecoder().decode(base64String);

        // 3. 生成唯一文件名
        String fileName = "signature_" + UUID.randomUUID().toString() + ".png";

        // 4. 确保上传目录存在
        File uploadDir = new File(signatureUploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // 5. 写入文件
        File destFile = new File(uploadDir, fileName);
        try (FileOutputStream fos = new FileOutputStream(destFile)) {
            fos.write(imageBytes);
        }

        // 6. 返回相对路径（供数据库存储和前端访问）
        return "/uploads/signatures/" + fileName;
    }
}