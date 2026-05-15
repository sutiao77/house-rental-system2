package com.kmbeast.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kmbeast.pojo.entity.RentalContract;
import com.kmbeast.pojo.vo.RentalContractVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RentalContractMapper extends BaseMapper<RentalContract> {

    int updateContractInfo(@Param("id") Long id,
                           @Param("contractFile") String contractFile,
                           @Param("rentStartDate") String rentStartDate,
                           @Param("rentEndDate") String rentEndDate,
                           @Param("note") String note,
                           @Param("status") Integer status);

    /**
     * 创建租房合同
     */
    @Insert({
            "INSERT INTO rental_contract(",
            "apply_id, user_id, landlord_id, house_id, contract_file,",
            "rent_start_date, rent_end_date, monthly_rent, deposit, status, create_time)",
            "VALUES(",
            "#{applyId}, #{userId}, #{landlordId}, #{houseId}, #{contractFile},",
            "#{rentStartDate}, #{rentEndDate}, #{monthlyRent}, #{deposit}, 0, NOW())"
    })
    int insert(RentalContract contract);

    /**
     * 用户查询自己的租房合同列表
     */
    @Select({
            "<script>",
            "SELECT ",
            "    rc.id,",
            "    rc.apply_id as applyId,",
            "    rc.user_id as userId,",
            "    u.username as userName,",
            "    rc.landlord_id as landlordId,",
            "    rc.house_id as houseId,",
            "    h.name as houseName,",
            "    rc.contract_file as contractFile,",
            "    DATE_FORMAT(rc.rent_start_date, '%Y-%m-%d') as rentStartDate,",
            "    DATE_FORMAT(rc.rent_end_date, '%Y-%m-%d') as rentEndDate,",
            "    rc.monthly_rent as monthlyRent,",
            "    rc.deposit,",
            "    rc.status,",
            "    rc.signer_name as signerName,",
            "    DATE_FORMAT(rc.signed_at, '%Y-%m-%d %H:%i:%s') as signedAt,",
            "    rc.signature_file as signatureFile,",
            "    DATE_FORMAT(rc.create_time, '%Y-%m-%d %H:%i:%s') as createTime",
            "FROM rental_contract rc",
            "LEFT JOIN user u ON rc.user_id = u.id",
            "LEFT JOIN house h ON rc.house_id = h.id",
            "WHERE rc.user_id = #{userId}",
            "ORDER BY rc.create_time DESC",
            "</script>"
    })
    List<RentalContractVO> listByUserId(@Param("userId") Long userId);

    /**
     * 房东查询自己的租房合同列表
     */
    @Select({
            "<script>",
            "SELECT ",
            "    rc.id,",
            "    rc.apply_id as applyId,",
            "    rc.user_id as userId,",
            "    u.username as userName,",
            "    rc.landlord_id as landlordId,",
            "    rc.house_id as houseId,",
            "    h.name as houseName,",
            "    rc.contract_file as contractFile,",
            "    DATE_FORMAT(rc.rent_start_date, '%Y-%m-%d') as rentStartDate,",
            "    DATE_FORMAT(rc.rent_end_date, '%Y-%m-%d') as rentEndDate,",
            "    rc.monthly_rent as monthlyRent,",
            "    rc.deposit,",
            "    rc.status,",
            "    rc.signer_name as signerName,",
            "    DATE_FORMAT(rc.signed_at, '%Y-%m-%d %H:%i:%s') as signedAt,",
            "    rc.signature_file as signatureFile,",
            "    DATE_FORMAT(rc.create_time, '%Y-%m-%d %H:%i:%s') as createTime",
            "FROM rental_contract rc",
            "LEFT JOIN user u ON rc.user_id = u.id",
            "LEFT JOIN house h ON rc.house_id = h.id",
            "WHERE rc.landlord_id = #{landlordId}",
            "ORDER BY rc.create_time DESC",
            "</script>"
    })
    List<RentalContractVO> listByLandlordId(@Param("landlordId") Long landlordId);

    /**
     * 用户签署合同（简洁版，仅设置状态和更新时间）
     */
    @Update("UPDATE rental_contract SET status = 1, updated_at = NOW() WHERE id = #{id}")
    int sign(@Param("id") Long id);

    /**
     * 根据申请ID查询合同（实体）
     */
    @Select("SELECT * FROM rental_contract WHERE apply_id = #{applyId}")
    RentalContract selectByApplyId(@Param("applyId") Long applyId);

    /**
     * 根据申请ID查询合同（VO）
     */
    @Select("SELECT * FROM rental_contract WHERE apply_id = #{applyId} LIMIT 1")
    RentalContractVO getByApplyId(Long applyId);

    @Delete("DELETE FROM rental_contract WHERE id = #{id}")
    void deleteById(Long id);

    @Select("SELECT * FROM rental_contract WHERE id = #{id}")
    RentalContract getById(Long id);

    @Update("UPDATE rental_contract SET contract_file = #{contractFile} WHERE id = #{id}")
    void updateContractFile(@Param("id") Long id, @Param("contractFile") String contractFile);

    /**
     * 签署并保存签署信息（签署人、签署时间、签名图片路径）
     */
    @Update("UPDATE rental_contract SET status = 1, signer_name = #{signerName}, signed_at = NOW(), signature_file = #{signatureFile}, updated_at = NOW() WHERE id = #{id}")
    int signWithInfo(@Param("id") Long id, @Param("signerName") String signerName, @Param("signatureFile") String signatureFile);
}