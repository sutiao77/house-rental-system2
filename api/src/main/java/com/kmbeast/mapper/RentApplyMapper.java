package com.kmbeast.mapper;

import com.kmbeast.pojo.dto.UserQueryDto;
import com.kmbeast.pojo.entity.RentApply;
import com.kmbeast.pojo.entity.User;
import com.kmbeast.pojo.vo.RentApplyVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RentApplyMapper {


    @Update("UPDATE rent_apply SET status = 1 WHERE id = #{id}")
    int agree(@Param("id") Long id);

    @Insert("INSERT INTO rent_apply(order_id, user_id, house_id, landlord_id, apply_reason, status, create_time) " +
            "VALUES(#{orderId}, #{userId}, #{houseId}, #{landlordId}, #{applyReason}, #{status}, NOW())")
    int insert(RentApply rentApply);

    @Select("SELECT COUNT(*) FROM rent_apply WHERE user_id=#{userId} AND house_id=#{houseId}")
    int countByUserAndHouse(@Param("userId") Long userId, @Param("houseId") Long houseId);

    /**
     * 房东查看收到的租房申请
     */
    @Select({
            "<script>",
            "SELECT ",
            "    ra.id,",
            "    ra.order_id as orderId,",
            "    ra.user_id as userId,",
            "    u.username as userName,",
            "    ra.house_id as houseId,",
            "    h.name as houseName,",
            "    ra.landlord_id as landlordId,",
            "    ra.apply_reason as applyReason,",
            "    ra.reject_reason as rejectReason,",
            "    ra.status,",
            "    DATE_FORMAT(ra.create_time, '%Y-%m-%d %H:%i:%s') as createTime",
            "FROM rent_apply ra",
            "LEFT JOIN user u ON ra.user_id = u.id",
            "LEFT JOIN house h ON ra.house_id = h.id",
            "WHERE ra.landlord_id = #{landlordId}",
            "ORDER BY ra.create_time DESC",
            "</script>"
    })
    List<RentApplyVO> listByLandlordId(@Param("landlordId") Long landlordId);

    @Update("UPDATE rent_apply SET status = 2, reject_reason = #{rejectReason} WHERE id = #{id}")
    void reject(@Param("id") Long id, @Param("rejectReason") String rejectReason);

    /**
     * 用户查看自己的租房申请
     */
    @Select("SELECT ra.id, " +
            "ra.order_id AS orderId, " +
            "ra.user_id AS userId, " +
            "ra.house_id AS houseId, " +
            "h.name AS houseName, " +
            "ra.landlord_id AS landlordId, " +
            "ra.apply_reason AS applyReason, " +
            "ra.status, " +
            "DATE_FORMAT(ra.create_time, '%Y-%m-%d %H:%i:%s') AS createTime, " +
            "ra.reject_reason AS rejectReason " +
            "FROM rent_apply ra " +
            "LEFT JOIN house h ON ra.house_id = h.id " +
            "WHERE ra.user_id = #{userId} " +
            "ORDER BY ra.create_time DESC")
    List<RentApplyVO> listByUserId(Long userId);
}