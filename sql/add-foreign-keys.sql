-- ============================================================
-- 为 E-R 图添加外键约束脚本
-- 运行前请先备份数据库！在 Navicat 中执行此 SQL 文件即可。
-- ============================================================

USE `house-rental`;

-- ============================================================
-- 第一步：将 area 表引擎从 MyISAM 改为 InnoDB
-- （MyISAM 不支持外键，其他表无法引用 area.id）
-- ============================================================
ALTER TABLE `area` ENGINE = InnoDB;


-- ============================================================
-- 第二步：添加外键约束
-- 说明：外键引用规则统一使用 ON DELETE SET NULL ON UPDATE CASCADE
--   - 父记录被删除时，子记录对应字段置 NULL（而非级联删除，避免误删数据）
--   - 父记录 ID 更新时，子记录同步更新
-- ============================================================

-- 1. landlord.user_id → user.id（房东归属用户）
ALTER TABLE `landlord`
  ADD CONSTRAINT `fk_landlord_user`
  FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 2. house.landlord_id → landlord.id（房源归属房东）
ALTER TABLE `house`
  ADD CONSTRAINT `fk_house_landlord`
  FOREIGN KEY (`landlord_id`) REFERENCES `landlord` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 3. house.community_id → community.id（房源所在小区）
ALTER TABLE `house`
  ADD CONSTRAINT `fk_house_community`
  FOREIGN KEY (`community_id`) REFERENCES `community` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 4. house.area_id → area.id（房源所在地区）
ALTER TABLE `house`
  ADD CONSTRAINT `fk_house_area`
  FOREIGN KEY (`area_id`) REFERENCES `area` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 5. community.area_id → area.id（小区所在地区）
ALTER TABLE `community`
  ADD CONSTRAINT `fk_community_area`
  FOREIGN KEY (`area_id`) REFERENCES `area` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 6. house_order_info.user_id → user.id（预约归属用户）
ALTER TABLE `house_order_info`
  ADD CONSTRAINT `fk_order_info_user`
  FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 7. house_order_info.house_id → house.id（预约归属房源）
ALTER TABLE `house_order_info`
  ADD CONSTRAINT `fk_order_info_house`
  FOREIGN KEY (`house_id`) REFERENCES `house` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 8. house_order_status.house_order_info_id → house_order_info.id（预约状态归属预约单）
ALTER TABLE `house_order_status`
  ADD CONSTRAINT `fk_order_status_order_info`
  FOREIGN KEY (`house_order_info_id`) REFERENCES `house_order_info` (`id`)
  ON DELETE CASCADE ON UPDATE CASCADE;

-- 9. evaluations_upvote.evaluations_id → evaluations.id（点赞归属评论）
--    注意：evaluations.id 为 INT UNSIGNED，evaluations_upvote.evaluations_id 为 INT
--    MySQL 8.0.16+ 自动兼容；旧版本执行失败时请执行注释中的修复语句
--    修复语句：ALTER TABLE `evaluations_upvote` MODIFY COLUMN `evaluations_id` int UNSIGNED NULL;
ALTER TABLE `evaluations_upvote`
  ADD CONSTRAINT `fk_upvote_evaluations`
  FOREIGN KEY (`evaluations_id`) REFERENCES `evaluations` (`id`)
  ON DELETE CASCADE ON UPDATE CASCADE;

-- 10. evaluations_upvote.user_id → user.id（点赞归属用户）
ALTER TABLE `evaluations_upvote`
  ADD CONSTRAINT `fk_upvote_user`
  FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 11. user_area.user_id → user.id（用户偏好地区归属用户）
ALTER TABLE `user_area`
  ADD CONSTRAINT `fk_user_area_user`
  FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ON DELETE CASCADE ON UPDATE CASCADE;

-- 12. user_area.area_id → area.id（用户偏好地区归属地区）
ALTER TABLE `user_area`
  ADD CONSTRAINT `fk_user_area_area`
  FOREIGN KEY (`area_id`) REFERENCES `area` (`id`)
  ON DELETE CASCADE ON UPDATE CASCADE;

-- 13. house_order_evaluations.user_id → user.id（看房评价归属用户）
ALTER TABLE `house_order_evaluations`
  ADD CONSTRAINT `fk_house_order_eval_user`
  FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 14. house_order_evaluations.house_order_info_id → house_order_info.id（看房评价归属预约单）
ALTER TABLE `house_order_evaluations`
  ADD CONSTRAINT `fk_house_order_eval_order_info`
  FOREIGN KEY (`house_order_info_id`) REFERENCES `house_order_info` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;

-- 15. rental_contract.apply_id → rent_apply.id（合同归属租约申请，BIGINT 类型一致）
ALTER TABLE `rental_contract`
  ADD CONSTRAINT `fk_rental_contract_apply`
  FOREIGN KEY (`apply_id`) REFERENCES `rent_apply` (`id`)
  ON DELETE SET NULL ON UPDATE CASCADE;


-- ============================================================
-- 第三步：以下关联因类型不匹配暂跳过（可在 Navicat ER 图中手动添加关联线）
-- 原因：rent_apply 和 rental_contract 的关联字段为 BIGINT，
--       而被引用表的主键为 INT / INT UNSIGNED，无法直接创建 FK
-- 涉及关联：
--   rent_apply.user_id     → user.id
--   rent_apply.house_id    → house.id
--   rent_apply.landlord_id → landlord.id
--   rental_contract.user_id     → user.id
--   rental_contract.house_id    → house.id
--   rental_contract.landlord_id → landlord.id
--
-- 如需强制创建，可先将 rent_apply / rental_contract 的相关字段从 BIGINT 改为 INT：
--   ALTER TABLE `rent_apply`
--     MODIFY COLUMN `user_id` int NULL,
--     MODIFY COLUMN `house_id` int NULL,
--     MODIFY COLUMN `landlord_id` int NULL;
--   ALTER TABLE `rental_contract`
--     MODIFY COLUMN `user_id` int NULL,
--     MODIFY COLUMN `house_id` int NULL,
--     MODIFY COLUMN `landlord_id` int NULL;
-- 然后再执行对应的 ADD CONSTRAINT 语句。
-- ============================================================
