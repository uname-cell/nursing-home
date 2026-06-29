/*
 Navicat Premium Dump SQL

 Source Server         : bishe
 Source Server Type    : MySQL
 Source Server Version : 80045 (8.0.45)
 Source Host           : localhost:3306
 Source Schema         : sunset_apartment

 Target Server Type    : MySQL
 Target Server Version : 80045 (8.0.45)
 File Encoding         : 65001

 Date: 23/06/2026 18:39:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for t_activity
-- ----------------------------
DROP TABLE IF EXISTS `t_activity`;
CREATE TABLE `t_activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '活动标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '活动内容',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '活动图片',
  `start_time` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `publisher_id` bigint NULL DEFAULT NULL COMMENT '发布人ID',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态：0-已下架，1-发布中',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 36 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '活动公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_activity
-- ----------------------------
INSERT INTO `t_activity` VALUES (17, '一起来吃屎', '围在一起吃屎', 'http://169.254.156.225:8079/files/94d24fcb372d499f8adeaa63acf36d92_20260505170903.png', '2026-05-05 00:00:00', '2026-05-06 00:00:00', 4, 0, 0, '2026-05-05 17:09:17', '2026-05-05 17:09:17');
INSERT INTO `t_activity` VALUES (18, '一起来吃屎', '发', '', '2026-05-26 00:00:00', '2026-05-27 00:00:00', 4, 1, 1, '2026-05-08 14:04:03', '2026-05-08 14:04:06');
INSERT INTO `t_activity` VALUES (19, '1', '1', '', '2026-05-16 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:17:30', '2026-05-14 16:17:30');
INSERT INTO `t_activity` VALUES (20, '222', '222', '', '2026-05-16 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:21:49', '2026-05-14 16:21:49');
INSERT INTO `t_activity` VALUES (21, '1111111', '11111111', '', '2026-05-16 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:25:19', '2026-05-14 16:25:19');
INSERT INTO `t_activity` VALUES (22, '666', '666', '', '2026-05-17 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:32:01', '2026-05-14 16:32:01');
INSERT INTO `t_activity` VALUES (23, '888', '888', '', '2026-05-20 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:36:25', '2026-05-14 16:36:25');
INSERT INTO `t_activity` VALUES (24, '000', '00', '', '2026-05-19 00:00:00', '2026-05-15 00:00:00', 4, 0, 0, '2026-05-14 16:36:59', '2026-05-14 16:36:59');
INSERT INTO `t_activity` VALUES (25, '9', '9', '', '2026-05-27 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 16:38:31', '2026-05-14 16:38:31');
INSERT INTO `t_activity` VALUES (26, '0000', '0000', '', '2026-05-28 00:00:00', '2026-05-15 00:00:00', 4, 0, 0, '2026-05-14 16:38:52', '2026-05-14 16:38:52');
INSERT INTO `t_activity` VALUES (27, '7777', '777', '', '2026-05-29 00:00:00', '2026-05-15 00:00:00', 4, 0, 0, '2026-05-14 16:45:55', '2026-05-14 16:45:55');
INSERT INTO `t_activity` VALUES (28, '777', '77777', '', '2026-05-22 00:00:00', '2026-05-15 00:00:00', 4, 0, 0, '2026-05-14 16:47:00', '2026-05-14 16:47:00');
INSERT INTO `t_activity` VALUES (29, '3333', '333', '', '2026-05-30 00:00:00', '2026-05-15 00:00:00', 4, 0, 0, '2026-05-14 16:58:54', '2026-05-14 16:58:54');
INSERT INTO `t_activity` VALUES (30, '3333', '3333', '', '2026-05-29 00:00:00', '2026-05-21 00:00:00', 4, 0, 0, '2026-05-14 16:59:38', '2026-05-14 16:59:38');
INSERT INTO `t_activity` VALUES (31, '11111', '11111', '', '2026-05-28 00:00:00', '2026-05-14 00:00:00', 4, 0, 0, '2026-05-14 17:02:24', '2026-05-14 17:02:24');
INSERT INTO `t_activity` VALUES (32, '88889', '77777777', '', '2026-05-22 00:00:00', '2026-05-23 00:00:00', 4, 0, 0, '2026-05-14 17:03:18', '2026-05-14 17:03:18');
INSERT INTO `t_activity` VALUES (33, '跳楼活动', '看谁先跳下去', 'http://169.254.156.225:8079/files/91e475dbf1fe4f81b81859f698ae3e0e_20260515110113.png', '2026-05-15 00:00:00', '2026-05-17 00:00:00', 6, 0, 0, '2026-05-14 18:07:18', '2026-05-14 18:07:18');
INSERT INTO `t_activity` VALUES (34, '答辩', '毕业答辩，只答不辩，疯狂道歉', 'http://169.254.156.225:8079/files/5438508b3b24480c9c1eebd0116d74b1_20260515105922.png', '2026-05-15 00:00:00', '2026-05-16 23:59:59', 4, 0, 0, '2026-05-15 11:00:10', '2026-05-15 11:00:10');
INSERT INTO `t_activity` VALUES (35, '看书活动', '看书', '', '2026-05-21 00:00:00', '2026-05-22 00:00:00', 4, 0, 0, '2026-05-21 14:48:02', '2026-05-21 14:48:02');

-- ----------------------------
-- Table structure for t_bill
-- ----------------------------
DROP TABLE IF EXISTS `t_bill`;
CREATE TABLE `t_bill`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `bill_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '账单编号',
  `elder_id` bigint NOT NULL COMMENT '老人ID',
  `bill_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '费用类型：bed-床位费，meal-餐饮费，care-护理费，other-其他',
  `amount` decimal(10, 2) NOT NULL COMMENT '金额',
  `bill_month` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账单月份（YYYY-MM）',
  `status` int NOT NULL DEFAULT 0 COMMENT '状态：0-未缴，1-已缴',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '缴费时间',
  `remark` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_bill_elder`(`elder_id` ASC) USING BTREE,
  INDEX `idx_bill_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '费用账单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_bill
-- ----------------------------
INSERT INTO `t_bill` VALUES (11, 'BILL20260505170639376', 9, 'bed', 4000.00, '2026-05', 1, '2026-05-05 17:42:10', '', 0, '2026-05-05 17:06:40', '2026-05-05 17:06:40');
INSERT INTO `t_bill` VALUES (12, 'BILL20260505194103238', 9, 'meal', 200.00, '2026-05', 1, '2026-05-05 19:41:19', '', 0, '2026-05-05 19:41:04', '2026-05-05 19:41:04');
INSERT INTO `t_bill` VALUES (13, 'BILL20260507215640629', 9, 'bed', 1000.00, '', 0, NULL, '', 1, '2026-05-07 21:56:40', '2026-05-07 21:56:51');
INSERT INTO `t_bill` VALUES (14, 'BILL20260507215812807', 9, 'meal', 100.00, '2026-05', 1, '2026-05-07 21:58:40', '欠钱不还', 0, '2026-05-07 21:58:13', '2026-05-07 21:58:13');
INSERT INTO `t_bill` VALUES (15, 'BILL20260507221705091', 9, 'other', 100000.00, '2026-05', 1, '2026-05-07 22:17:11', '', 0, '2026-05-07 22:17:05', '2026-05-07 22:17:05');
INSERT INTO `t_bill` VALUES (16, 'BILL20260507223022973', 9, 'bed', 1.00, '2026-05', 1, '2026-05-14 18:16:10', '', 0, '2026-05-07 22:30:23', '2026-05-07 22:30:23');
INSERT INTO `t_bill` VALUES (17, 'BILL20260514183713704', 16, 'bed', 40000.00, '2026-05', 1, '2026-05-14 18:45:30', '特殊照顾', 0, '2026-05-14 18:37:14', '2026-05-14 18:37:14');
INSERT INTO `t_bill` VALUES (18, 'BILL20260514230555262', 16, 'bed', 500000.00, '2026-05', 1, '2026-05-14 23:06:02', '', 0, '2026-05-14 23:05:55', '2026-05-14 23:05:55');
INSERT INTO `t_bill` VALUES (19, 'BILL20260514230645821', 16, 'meal', 10000000.00, '', 1, '2026-05-14 23:07:01', '', 1, '2026-05-14 23:06:45', '2026-05-15 11:16:21');
INSERT INTO `t_bill` VALUES (20, 'BILL20260516090417259', 16, 'meal', 500.00, '2026-05', 1, '2026-05-21 14:46:11', '', 0, '2026-05-16 09:04:17', '2026-05-16 09:04:17');
INSERT INTO `t_bill` VALUES (21, 'BILL20260516131114736', 16, 'care', 100.00, '2026-05', 1, '2026-05-16 13:11:32', '', 0, '2026-05-16 13:11:15', '2026-05-16 13:11:15');
INSERT INTO `t_bill` VALUES (22, 'BILL20260521144331757', 17, 'bed', 2000.00, '2026-05', 0, NULL, '', 0, '2026-05-21 14:43:32', '2026-05-21 14:43:32');

-- ----------------------------
-- Table structure for t_elder
-- ----------------------------
DROP TABLE IF EXISTS `t_elder`;
CREATE TABLE `t_elder`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '老人姓名',
  `gender` int NULL DEFAULT NULL COMMENT '性别：0-女，1-男',
  `age` int NULL DEFAULT NULL COMMENT '年龄',
  `id_card` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '身份证号',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '照片',
  `room_id` bigint NULL DEFAULT NULL COMMENT '房间ID',
  `check_in_date` date NULL DEFAULT NULL COMMENT '入住日期',
  `check_out_date` date NULL DEFAULT NULL COMMENT '退住日期',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态：0-已退住，1-在住',
  `family_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家属姓名',
  `family_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家属电话',
  `family_relation` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '与老人关系',
  `emergency_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人姓名',
  `emergency_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人电话',
  `medical_history` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '病史',
  `allergy` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '过敏史',
  `dietary_taboo` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '饮食禁忌',
  `health_note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '健康备注',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_elder_room`(`room_id` ASC) USING BTREE,
  INDEX `idx_elder_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '老人表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_elder
-- ----------------------------
INSERT INTO `t_elder` VALUES (9, '王中王', 1, 70, '514268462536248956', '18645239461', 'http://169.254.156.225:8079/files/53e6f4de4f72426ea0fc3dc5664336e2_20260505170533.png', 9, '2026-05-05', NULL, 1, '', '', '', '', '', '肠胃病', '无', '不能吃辣', '良好', 0, '2026-05-05 17:06:08', '2026-05-05 17:06:08');
INSERT INTO `t_elder` VALUES (10, '李广林', 1, 80, '1', '1', '', 10, '2026-05-14', '2026-05-14', 0, '刘博', '1', '儿子', '李剑东', '1', NULL, NULL, NULL, NULL, 1, '2026-05-14 17:09:11', '2026-05-14 17:10:05');
INSERT INTO `t_elder` VALUES (11, '李广林', 1, 70, '', '', '', 10, '2026-05-14', '2026-05-14', 0, '', '', '', '', '', NULL, NULL, NULL, NULL, 1, '2026-05-14 17:10:15', '2026-05-14 17:10:24');
INSERT INTO `t_elder` VALUES (12, '', 1, 70, '111111111111111111', '11111111111', '', 10, '2026-05-14', '2026-05-14', 0, '', '', '', '', '', NULL, NULL, NULL, NULL, 1, '2026-05-14 17:14:49', '2026-05-14 17:18:40');
INSERT INTO `t_elder` VALUES (13, '李广林', 1, 80, '111111111111111111', '11111111111', '', 19, '2026-05-14', '2026-05-14', 0, '', '', '', '', '', NULL, NULL, NULL, NULL, 1, '2026-05-14 17:19:12', '2026-05-14 18:26:25');
INSERT INTO `t_elder` VALUES (14, '李广林', 1, 70, '111111111111111111', '11111111111', '', 27, '2026-05-14', '2026-05-14', 0, '', '', '', '', '', NULL, NULL, NULL, NULL, 1, '2026-05-14 18:33:34', '2026-05-14 18:33:59');
INSERT INTO `t_elder` VALUES (15, '李广林', 1, 70, '111111111111111111', '11111111111', '', 19, '2026-05-14', '2026-05-14', 0, '', '', '', '', '', NULL, NULL, NULL, NULL, 1, '2026-05-14 18:34:17', '2026-05-14 18:35:10');
INSERT INTO `t_elder` VALUES (16, '李广林', 1, 70, '111111111111111111', '11111111111', 'http://169.254.156.225:8079/files/4ac11b2f68264a72a0fbc1868754d678_20260514234907.png', 28, '2026-05-14', NULL, 1, '', '', '', '', '', '', '', '', NULL, 0, '2026-05-14 18:36:19', '2026-05-14 18:36:19');
INSERT INTO `t_elder` VALUES (17, '黎明', 1, 88, '333333333333333333', '11111111111', '', 25, '2026-05-21', NULL, 1, '', '', '', '', '', NULL, NULL, NULL, NULL, 0, '2026-05-21 14:42:23', '2026-05-21 14:42:23');

-- ----------------------------
-- Table structure for t_health_record
-- ----------------------------
DROP TABLE IF EXISTS `t_health_record`;
CREATE TABLE `t_health_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `elder_id` bigint NOT NULL COMMENT '老人ID',
  `record_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '记录类型：checkup-体检，medication-用药，care-护理',
  `record_date` date NOT NULL COMMENT '记录日期',
  `blood_pressure` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '血压',
  `heart_rate` int NULL DEFAULT NULL COMMENT '心率',
  `blood_sugar` decimal(5, 2) NULL DEFAULT NULL COMMENT '血糖',
  `temperature` decimal(4, 1) NULL DEFAULT NULL COMMENT '体温',
  `weight` decimal(5, 2) NULL DEFAULT NULL COMMENT '体重',
  `medicine_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '药品名称',
  `dosage` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用量',
  `frequency` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用药频次',
  `care_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '护理内容/护理计划',
  `care_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '护理类型：daily-日常护理，special-特殊护理，plan-护理计划',
  `note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID（护理员）',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_health_elder`(`elder_id` ASC) USING BTREE,
  INDEX `idx_health_type`(`record_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '健康记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_health_record
-- ----------------------------
INSERT INTO `t_health_record` VALUES (14, 9, 'checkup', '2026-05-05', '140/90', 80, 12.00, 36.5, 144.00, NULL, NULL, NULL, NULL, NULL, '无', 2, 0, '2026-05-05 17:07:46', '2026-05-05 17:07:46');
INSERT INTO `t_health_record` VALUES (15, 9, 'medication', '2026-05-05', NULL, NULL, NULL, NULL, NULL, '伟哥', '5mg', '一餐一颗', NULL, NULL, '', 2, 0, '2026-05-05 17:08:21', '2026-05-05 17:08:21');
INSERT INTO `t_health_record` VALUES (16, 9, 'care', '2026-05-05', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '洗脚', 'special', '', NULL, 0, '2026-05-05 17:08:32', '2026-05-05 17:08:32');
INSERT INTO `t_health_record` VALUES (17, 9, 'checkup', '2026-05-09', '111/11', 111, 4.00, 35.0, 20.00, NULL, NULL, NULL, NULL, NULL, '', 2, 0, '2026-05-09 13:45:59', '2026-05-09 13:45:59');
INSERT INTO `t_health_record` VALUES (18, 9, 'medication', '2026-05-09', NULL, NULL, NULL, NULL, NULL, '222', '1111', '11', NULL, NULL, '1', 2, 0, '2026-05-09 13:47:45', '2026-05-09 13:47:45');
INSERT INTO `t_health_record` VALUES (19, 9, 'care', '2026-05-09', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'aa', 'daily', '', NULL, 0, '2026-05-09 13:50:03', '2026-05-09 13:50:03');
INSERT INTO `t_health_record` VALUES (20, 13, 'checkup', '2026-05-14', '', 46, 11.00, 45.0, 20.00, NULL, NULL, NULL, NULL, NULL, '', 2, 1, '2026-05-14 17:33:37', '2026-05-15 10:44:04');
INSERT INTO `t_health_record` VALUES (21, 16, 'checkup', '2026-05-14', '44', 66, 30.00, 35.0, 44.00, NULL, NULL, NULL, NULL, NULL, '', 2, 0, '2026-05-14 23:21:15', '2026-05-14 23:21:15');
INSERT INTO `t_health_record` VALUES (22, 16, 'checkup', '2026-05-15', '11', 180, 30.00, 45.0, 300.00, NULL, NULL, NULL, NULL, NULL, '', 2, 0, '2026-05-15 10:44:19', '2026-05-15 10:44:19');
INSERT INTO `t_health_record` VALUES (23, 16, 'medication', '2026-05-15', NULL, NULL, NULL, NULL, NULL, '伟哥', '100mg', '一小时一次', NULL, NULL, '放养', 2, 0, '2026-05-15 10:44:52', '2026-05-15 10:44:52');
INSERT INTO `t_health_record` VALUES (24, 16, 'checkup', '2026-05-16', '11/1', 180, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '', 2, 0, '2026-05-16 13:13:16', '2026-05-16 13:13:16');
INSERT INTO `t_health_record` VALUES (25, 17, 'checkup', '2026-05-21', '140/90', 180, 30.00, 45.0, 300.00, NULL, NULL, NULL, NULL, NULL, '', 2, 0, '2026-05-21 14:49:46', '2026-05-21 14:49:46');

-- ----------------------------
-- Table structure for t_inventory
-- ----------------------------
DROP TABLE IF EXISTS `t_inventory`;
CREATE TABLE `t_inventory`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `item_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物资名称',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '物资分类',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '单位',
  `quantity` int NOT NULL DEFAULT 0 COMMENT '当前库存数量',
  `warning_quantity` int NULL DEFAULT 10 COMMENT '预警数量',
  `record_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '记录类型：stock-库存，in-入库，out-出库',
  `change_quantity` int NULL DEFAULT NULL COMMENT '变动数量',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '物资库存表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_inventory
-- ----------------------------
INSERT INTO `t_inventory` VALUES (15, '口罩', '医疗用品', '个', 4, 5, 'stock', NULL, 4, NULL, 0, '2026-05-05 17:09:50', '2026-05-07 22:52:20');
INSERT INTO `t_inventory` VALUES (16, '口罩', '医疗用品', '个', 0, 10, 'out', -6, 4, '', 0, '2026-05-07 22:52:21', '2026-05-07 22:52:21');
INSERT INTO `t_inventory` VALUES (17, '牛奶', '食品', '箱', 10, 8, 'stock', NULL, 4, NULL, 0, '2026-05-15 11:09:30', '2026-05-15 11:09:30');

-- ----------------------------
-- Table structure for t_menu
-- ----------------------------
DROP TABLE IF EXISTS `t_menu`;
CREATE TABLE `t_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `week_day` int NOT NULL COMMENT '星期几：1-7',
  `meal_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '餐次：breakfast-早餐，lunch-午餐，dinner-晚餐',
  `dishes` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '菜品内容',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜品图片',
  `note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_menu_weekday`(`week_day` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '餐饮菜单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_menu
-- ----------------------------
INSERT INTO `t_menu` VALUES (16, 1, 'lunch', '鸿门宴', 'http://169.254.156.225:8079/files/a628a80b959e4e4e891b31581ed6d344_20260505171015.png', '', 4, 0, '2026-05-05 17:10:17', '2026-05-05 17:10:17');
INSERT INTO `t_menu` VALUES (17, 1, 'breakfast', '包子稀饭馒头', 'http://169.254.156.225:8079/files/46eecacaa11744249765f86fed824589_20260515110220.jpg', '', 4, 0, '2026-05-15 11:02:26', '2026-05-15 11:02:26');
INSERT INTO `t_menu` VALUES (18, 6, 'breakfast', '垃圾食品', 'http://169.254.156.225:8079/files/ae0f352146c64817b658557d68f53d6a_20260515112255.jpg', '', 4, 0, '2026-05-15 11:22:57', '2026-05-15 11:22:57');
INSERT INTO `t_menu` VALUES (19, 6, 'lunch', '海鲜', 'http://169.254.156.225:8079/files/53f631f40329444493657c451e5dabeb_20260515112310.jpg', '', 4, 0, '2026-05-15 11:23:14', '2026-05-15 11:23:14');
INSERT INTO `t_menu` VALUES (20, 5, 'dinner', '牛排', 'http://169.254.156.225:8079/files/664ea38bb3684332acb68dc5486f3cd7_20260515112353.jpg', '', 4, 0, '2026-05-15 11:24:00', '2026-05-15 11:24:00');
INSERT INTO `t_menu` VALUES (21, 5, 'breakfast', '包子馒头稀饭', 'http://169.254.156.225:8079/files/f00ffe65ce8e47afb40a4e0836cc075f_20260515112414.jpg', '', 4, 0, '2026-05-15 11:24:27', '2026-05-15 11:24:27');
INSERT INTO `t_menu` VALUES (22, 5, 'breakfast', '包子稀饭', '', '', 4, 1, '2026-05-15 11:24:35', '2026-05-15 11:27:44');

-- ----------------------------
-- Table structure for t_operation_log
-- ----------------------------
DROP TABLE IF EXISTS `t_operation_log`;
CREATE TABLE `t_operation_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `module` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作模块',
  `operation` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作描述',
  `method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `request_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求URL',
  `request_params` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求参数',
  `response_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '响应结果',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人用户名',
  `operator_role` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人角色',
  `operator_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人IP',
  `duration` bigint NULL DEFAULT NULL COMMENT '执行时长（毫秒）',
  `status` int NULL DEFAULT 1 COMMENT '操作状态：0-失败，1-成功',
  `error_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '错误信息',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_operation_log_module`(`module` ASC) USING BTREE,
  INDEX `idx_operation_log_operator`(`operator_name` ASC) USING BTREE,
  INDEX `idx_operation_log_create_time`(`create_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 402 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '操作日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_operation_log
-- ----------------------------
INSERT INTO `t_operation_log` VALUES (40, '健康管理', '删除健康记录', 'DELETE', '/api/health-record/11', '{\"id\":11}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 121, 1, NULL, '2026-01-21 14:18:22');
INSERT INTO `t_operation_log` VALUES (41, '健康管理', '删除健康记录', 'DELETE', '/api/health-record/10', '{\"id\":10}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 9, 1, NULL, '2026-01-21 14:18:26');
INSERT INTO `t_operation_log` VALUES (42, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 130, 1, NULL, '2026-01-21 14:28:14');
INSERT INTO `t_operation_log` VALUES (43, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":1,\"facility\":\"空调\",\"problem\":\"1\",\"image\":\"http://172.27.208.1:8079/files/05981700d4564306a0211695ba837e9e_20260121142940.jpg\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 319, 1, NULL, '2026-01-21 14:29:43');
INSERT INTO `t_operation_log` VALUES (44, '维修管理', '接单处理', 'PUT', '/api/repair/handle/4', '{\"id\":4,\"handleNote\":\"我接\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 31, 1, NULL, '2026-01-21 14:30:19');
INSERT INTO `t_operation_log` VALUES (45, '维修管理', '完成维修', 'PUT', '/api/repair/finish/4', '{\"id\":4,\"handleNote\":\"完成\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 20, 1, NULL, '2026-01-21 14:30:59');
INSERT INTO `t_operation_log` VALUES (46, '库存管理', '物资入库', 'POST', '/api/inventory/stock-in/1', '{\"note\":\"\",\"quantity\":2,\"id\":1}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 72, 1, NULL, '2026-01-21 14:32:24');
INSERT INTO `t_operation_log` VALUES (47, '库存管理', '物资入库', 'POST', '/api/inventory/stock-in/1', '{\"note\":\"\",\"quantity\":2,\"id\":1}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 21, 1, NULL, '2026-01-21 14:32:24');
INSERT INTO `t_operation_log` VALUES (48, '库存管理', '物资入库', 'POST', '/api/inventory/stock-in/1', '{\"note\":\"\",\"quantity\":1,\"id\":1}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 13, 1, NULL, '2026-01-21 14:32:28');
INSERT INTO `t_operation_log` VALUES (49, '库存管理', '物资出库', 'POST', '/api/inventory/stock-out/1', '{\"note\":\"\",\"quantity\":4,\"id\":1}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 14, 1, NULL, '2026-01-21 14:32:31');
INSERT INTO `t_operation_log` VALUES (50, '库存管理', '更新物资', 'PUT', '/api/inventory/update', '{\"dto\":{\"id\":1,\"itemName\":\"医用口罩1\",\"category\":\"护理用品\",\"unit\":\"个\",\"quantity\":501,\"warningQuantity\":101,\"recordType\":\"stock\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 52, 1, NULL, '2026-01-21 14:32:43');
INSERT INTO `t_operation_log` VALUES (51, '库存管理', '新增物资', 'POST', '/api/inventory/add', '{\"dto\":{\"itemName\":\"1\",\"category\":\"医疗用品\",\"unit\":\"1\",\"quantity\":1,\"warningQuantity\":11,\"recordType\":\"stock\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 7, 1, NULL, '2026-01-21 14:32:52');
INSERT INTO `t_operation_log` VALUES (52, '库存管理', '删除物资', 'DELETE', '/api/inventory/12', '{\"id\":12}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 68, 1, NULL, '2026-01-21 14:32:56');
INSERT INTO `t_operation_log` VALUES (53, '餐饮管理', '更新菜单', 'PUT', '/api/menu/update', '{\"dto\":{\"id\":1,\"weekDay\":1,\"mealType\":\"breakfast\",\"dishes\":\"白粥、馒头、咸菜\",\"image\":\"http://127.0.0.1:8079/files/img6.jpg\",\"note\":\"没\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 98, 1, NULL, '2026-01-21 14:54:22');
INSERT INTO `t_operation_log` VALUES (54, '库存管理', '更新物资', 'PUT', '/api/inventory/update', '{\"dto\":{\"id\":1,\"itemName\":\"医用口罩1\",\"category\":\"护理用品\",\"unit\":\"个\",\"quantity\":501,\"warningQuantity\":500,\"recordType\":\"stock\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 19, 1, NULL, '2026-01-21 14:58:35');
INSERT INTO `t_operation_log` VALUES (55, '库存管理', '更新物资', 'PUT', '/api/inventory/update', '{\"dto\":{\"id\":1,\"itemName\":\"医用口罩1\",\"category\":\"护理用品\",\"unit\":\"个\",\"quantity\":501,\"warningQuantity\":500,\"recordType\":\"stock\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 12, 1, NULL, '2026-01-21 14:59:43');
INSERT INTO `t_operation_log` VALUES (56, '库存管理', '物资出库', 'POST', '/api/inventory/stock-out/2', '{\"note\":\"\",\"quantity\":20,\"id\":2}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 63, 1, NULL, '2026-01-21 15:01:29');
INSERT INTO `t_operation_log` VALUES (57, '库存管理', '物资出库', 'POST', '/api/inventory/stock-out/1', '{\"note\":\"\",\"quantity\":1,\"id\":1}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 23, 1, NULL, '2026-01-21 15:02:00');
INSERT INTO `t_operation_log` VALUES (58, '老人档案', '删除老人', 'DELETE', '/api/elder/5', '{\"id\":5}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 119, 1, NULL, '2026-01-21 15:19:18');
INSERT INTO `t_operation_log` VALUES (59, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"1\",\"gender\":1,\"age\":70,\"idCard\":\"1\",\"phone\":\"1\",\"roomId\":7,\"familyName\":\"1\",\"familyPhone\":\"1\",\"familyRelation\":\"1\",\"emergencyName\":\"1\",\"emergencyPhone\":\"1\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 291, 1, NULL, '2026-01-21 15:20:47');
INSERT INTO `t_operation_log` VALUES (60, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/6', '{\"id\":6}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 57, 1, NULL, '2026-01-21 15:20:50');
INSERT INTO `t_operation_log` VALUES (61, '维修管理', '接单处理', 'PUT', '/api/repair/handle/3', '{\"id\":3,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 161, 1, NULL, '2026-01-21 15:50:09');
INSERT INTO `t_operation_log` VALUES (62, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"1\",\"content\":\"1\",\"image\":\"\",\"startTime\":\"2026-01-21 00:00:00\",\"endTime\":\"2026-01-21 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 80, 1, NULL, '2026-01-21 15:55:49');
INSERT INTO `t_operation_log` VALUES (63, '活动公告', '删除活动', 'DELETE', '/api/activity/14', '{\"id\":14}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 61, 1, NULL, '2026-01-21 15:56:01');
INSERT INTO `t_operation_log` VALUES (64, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"1\",\"content\":\"1\",\"image\":\"http://172.27.208.1:8079/files/9611e91efec641c4a984f8a9c0f21ddc_20260121155607.jpg\",\"startTime\":\"2026-01-21 00:00:00\",\"endTime\":\"2026-01-22 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 14, 1, NULL, '2026-01-21 15:56:15');
INSERT INTO `t_operation_log` VALUES (65, '活动公告', '删除活动', 'DELETE', '/api/activity/15', '{\"id\":15}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 24, 1, NULL, '2026-01-21 15:56:24');
INSERT INTO `t_operation_log` VALUES (66, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"1\",\"content\":\"1\",\"image\":\"\",\"startTime\":\"2026-01-21 00:00:00\",\"endTime\":\"2026-01-23 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 108, 1, NULL, '2026-01-21 16:00:28');
INSERT INTO `t_operation_log` VALUES (67, '活动公告', '删除活动', 'DELETE', '/api/activity/16', '{\"id\":16}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 105, 1, NULL, '2026-01-21 16:00:32');
INSERT INTO `t_operation_log` VALUES (68, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 188, 1, NULL, '2026-01-21 16:25:35');
INSERT INTO `t_operation_log` VALUES (69, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 22, 1, NULL, '2026-01-21 16:25:40');
INSERT INTO `t_operation_log` VALUES (70, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 6, 1, NULL, '2026-01-21 16:25:48');
INSERT INTO `t_operation_log` VALUES (71, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 33, 1, NULL, '2026-01-21 16:40:19');
INSERT INTO `t_operation_log` VALUES (72, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 8, 1, NULL, '2026-01-21 16:40:45');
INSERT INTO `t_operation_log` VALUES (73, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 51, 1, NULL, '2026-01-21 17:04:30');
INSERT INTO `t_operation_log` VALUES (74, '老人档案', '删除老人', 'DELETE', '/api/elder/6', '{\"id\":6}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 197, 1, NULL, '2026-01-21 17:51:54');
INSERT INTO `t_operation_log` VALUES (75, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":4,\"billType\":\"bed\",\"amount\":1,\"billMonth\":\"\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 188, 1, NULL, '2026-01-21 17:55:03');
INSERT INTO `t_operation_log` VALUES (76, '费用账单', '删除账单', 'DELETE', '/api/bill/6', '{\"id\":6}', NULL, 1, 'admin', 'admin', '127.0.0.1', 20, 0, '已缴费账单无法删除', '2026-01-21 17:57:20');
INSERT INTO `t_operation_log` VALUES (77, '费用账单', '删除账单', 'DELETE', '/api/bill/6', '{\"id\":6}', NULL, 1, 'admin', 'admin', '127.0.0.1', 7, 0, '已缴费账单无法删除', '2026-01-21 17:57:42');
INSERT INTO `t_operation_log` VALUES (78, '费用账单', '删除账单', 'DELETE', '/api/bill/6', '{\"id\":6}', NULL, 1, 'admin', 'admin', '127.0.0.1', 8, 0, '已缴费账单无法删除', '2026-01-21 17:57:47');
INSERT INTO `t_operation_log` VALUES (79, '费用账单', '删除账单', 'DELETE', '/api/bill/1', '{\"id\":1}', NULL, 1, 'admin', 'admin', '127.0.0.1', 6, 0, '已缴费账单无法删除', '2026-01-21 17:57:57');
INSERT INTO `t_operation_log` VALUES (80, '费用账单', '删除账单', 'DELETE', '/api/bill/6', '{\"id\":6}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 73, 1, NULL, '2026-01-21 18:02:22');
INSERT INTO `t_operation_log` VALUES (81, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 333, 1, NULL, '2026-01-24 10:38:50');
INSERT INTO `t_operation_log` VALUES (82, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-01-24 10:38:59');
INSERT INTO `t_operation_log` VALUES (83, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"1\",\"gender\":1,\"age\":70,\"idCard\":\"1\",\"phone\":\"1\",\"avatar\":\"http://127.0.0.1:8079/files/avatar6.jpg\",\"roomId\":5,\"status\":1,\"familyName\":\"1\",\"familyPhone\":\"1\",\"familyRelation\":\"1\",\"emergencyName\":\"1\",\"emergencyPhone\":\"1\",\"medicalHistory\":\"高血压、糖尿病\",\"allergy\":\"青霉素\",\"dietaryTaboo\":\"低糖低盐\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 84, 1, NULL, '2026-01-24 10:39:37');
INSERT INTO `t_operation_log` VALUES (84, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"黄爷爷\",\"gender\":1,\"age\":70,\"idCard\":\"5\",\"phone\":\"1\",\"roomId\":7,\"familyName\":\"5\",\"familyPhone\":\"4\",\"familyRelation\":\"5\",\"emergencyName\":\"5\",\"emergencyPhone\":\"5\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 17, 1, NULL, '2026-01-24 10:41:03');
INSERT INTO `t_operation_log` VALUES (85, '老人档案', '删除老人', 'DELETE', '/api/elder/7', '{\"id\":7}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 0, '在住老人无法删除，请先办理退住', '2026-01-24 10:41:06');
INSERT INTO `t_operation_log` VALUES (86, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/7', '{\"id\":7}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 17, 1, NULL, '2026-01-24 10:41:11');
INSERT INTO `t_operation_log` VALUES (87, '老人档案', '删除老人', 'DELETE', '/api/elder/7', '{\"id\":7}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 28, 1, NULL, '2026-01-24 10:41:13');
INSERT INTO `t_operation_log` VALUES (88, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 246, 1, NULL, '2026-01-24 10:45:12');
INSERT INTO `t_operation_log` VALUES (89, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 14, 1, NULL, '2026-01-24 10:46:26');
INSERT INTO `t_operation_log` VALUES (90, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/8', '{\"id\":8}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 39, 1, NULL, '2026-01-24 10:47:02');
INSERT INTO `t_operation_log` VALUES (91, '老人档案', '删除老人', 'DELETE', '/api/elder/8', '{\"id\":8}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 35, 1, NULL, '2026-01-24 10:47:04');
INSERT INTO `t_operation_log` VALUES (92, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 12, 1, NULL, '2026-01-24 10:47:24');
INSERT INTO `t_operation_log` VALUES (93, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 131, 1, NULL, '2026-01-24 10:51:44');
INSERT INTO `t_operation_log` VALUES (94, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":2,\"facility\":\"222\",\"problem\":\"222\",\"reporterId\":1}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 6, 1, NULL, '2026-05-02 22:29:24');
INSERT INTO `t_operation_log` VALUES (95, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":3,\"facility\":\"444\",\"problem\":\"4444\",\"reporterId\":1}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 27, 1, NULL, '2026-05-02 22:32:38');
INSERT INTO `t_operation_log` VALUES (96, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 73, 1, NULL, '2026-05-02 22:33:10');
INSERT INTO `t_operation_log` VALUES (97, '维修管理', '接单处理', 'PUT', '/api/repair/handle/6', '{\"id\":6,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 12, 1, NULL, '2026-05-02 22:33:16');
INSERT INTO `t_operation_log` VALUES (98, '维修管理', '接单处理', 'PUT', '/api/repair/handle/6', '{\"id\":6,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 20, 1, NULL, '2026-05-02 22:39:18');
INSERT INTO `t_operation_log` VALUES (99, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":5,\"facility\":\"5555\",\"problem\":\"555\",\"reporterId\":1}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 26, 1, NULL, '2026-05-02 22:39:33');
INSERT INTO `t_operation_log` VALUES (100, '维修管理', '接单处理', 'PUT', '/api/repair/handle/7', '{\"id\":7,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 7, 1, NULL, '2026-05-02 22:39:46');
INSERT INTO `t_operation_log` VALUES (101, '维修管理', '完成维修', 'PUT', '/api/repair/finish/6', '{\"id\":6,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 8, 1, NULL, '2026-05-02 22:39:48');
INSERT INTO `t_operation_log` VALUES (102, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 17, 1, NULL, '2026-05-02 22:40:05');
INSERT INTO `t_operation_log` VALUES (103, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":1,\"facility\":\"1\",\"problem\":\"1\",\"reporterId\":1}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 28, 1, NULL, '2026-05-02 23:15:24');
INSERT INTO `t_operation_log` VALUES (104, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 83, 1, NULL, '2026-05-02 23:33:42');
INSERT INTO `t_operation_log` VALUES (105, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-02 23:59:10');
INSERT INTO `t_operation_log` VALUES (106, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":1,\"billType\":\"care\",\"amount\":9000,\"billMonth\":\"\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 9, 1, NULL, '2026-05-02 23:59:38');
INSERT INTO `t_operation_log` VALUES (107, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/9', '{\"id\":9}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 13, 1, NULL, '2026-05-03 00:02:35');
INSERT INTO `t_operation_log` VALUES (108, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 172, 1, NULL, '2026-05-05 11:00:21');
INSERT INTO `t_operation_log` VALUES (109, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 8, 1, NULL, '2026-05-05 11:02:27');
INSERT INTO `t_operation_log` VALUES (110, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-05 11:03:02');
INSERT INTO `t_operation_log` VALUES (111, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 106, 1, NULL, '2026-05-05 14:30:37');
INSERT INTO `t_operation_log` VALUES (112, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 1, NULL, '2026-05-05 14:42:41');
INSERT INTO `t_operation_log` VALUES (113, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":1,\"billType\":\"bed\",\"amount\":9999,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 12, 1, NULL, '2026-05-05 14:42:59');
INSERT INTO `t_operation_log` VALUES (114, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-05-05 15:54:10');
INSERT INTO `t_operation_log` VALUES (115, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 0, 1, NULL, '2026-05-05 15:54:45');
INSERT INTO `t_operation_log` VALUES (116, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 3, 1, NULL, '2026-05-05 15:55:53');
INSERT INTO `t_operation_log` VALUES (117, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 7, 1, NULL, '2026-05-05 17:02:59');
INSERT INTO `t_operation_log` VALUES (118, '用户管理', '更新用户状态', 'PUT', '/api/user/status/2', '{\"id\":2,\"status\":0}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 6, 1, NULL, '2026-05-05 17:03:32');
INSERT INTO `t_operation_log` VALUES (119, '用户管理', '更新用户状态', 'PUT', '/api/user/status/2', '{\"id\":2,\"status\":1}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 4, 1, NULL, '2026-05-05 17:03:33');
INSERT INTO `t_operation_log` VALUES (120, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"王中王\",\"gender\":1,\"age\":70,\"idCard\":\"516248659736254896\",\"phone\":\"\",\"avatar\":\"http://169.254.156.225:8079/files/919347104a424abea6371ba7ef1f1387_20260505170345.png\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 23, 0, '房间不存在', '2026-05-05 17:04:12');
INSERT INTO `t_operation_log` VALUES (121, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"王中王\",\"gender\":1,\"age\":70,\"idCard\":\"514268462536248956\",\"phone\":\"1864523946\",\"avatar\":\"http://169.254.156.225:8079/files/53e6f4de4f72426ea0fc3dc5664336e2_20260505170533.png\",\"roomId\":9,\"checkInDate\":\"2026-05-05\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 11, 1, NULL, '2026-05-05 17:06:08');
INSERT INTO `t_operation_log` VALUES (122, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":9,\"billType\":\"bed\",\"amount\":4000,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-05-05 17:06:40');
INSERT INTO `t_operation_log` VALUES (123, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 1, 1, NULL, '2026-05-05 17:07:00');
INSERT INTO `t_operation_log` VALUES (124, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-05\",\"bloodPressure\":\"140/90\",\"heartRate\":80,\"bloodSugar\":12,\"temperature\":36.5,\"weight\":144,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-05 17:07:46');
INSERT INTO `t_operation_log` VALUES (125, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":14,\"elderId\":9,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-05\",\"bloodPressure\":\"140/90\",\"heartRate\":80,\"bloodSugar\":12,\"temperature\":36.5,\"weight\":144,\"note\":\"无\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-05 17:07:58');
INSERT INTO `t_operation_log` VALUES (126, '健康管理', '新增用药记录', 'POST', '/api/health-record/medication', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-05\",\"medicineName\":\"伟哥\",\"dosage\":\"5mg\",\"frequency\":\"一餐一颗\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 6, 1, NULL, '2026-05-05 17:08:21');
INSERT INTO `t_operation_log` VALUES (127, '健康管理', '新增护理记录', 'POST', '/api/health-record/care', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-05\",\"careContent\":\"洗脚\",\"careType\":\"special\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 1, 1, NULL, '2026-05-05 17:08:32');
INSERT INTO `t_operation_log` VALUES (128, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 0, 1, NULL, '2026-05-05 17:08:43');
INSERT INTO `t_operation_log` VALUES (129, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"一起来吃屎\",\"content\":\"围在一起吃屎\",\"image\":\"http://169.254.156.225:8079/files/94d24fcb372d499f8adeaa63acf36d92_20260505170903.png\",\"startTime\":\"2026-05-05 00:00:00\",\"endTime\":\"2026-05-06 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-05 17:09:17');
INSERT INTO `t_operation_log` VALUES (130, '库存管理', '新增物资', 'POST', '/api/inventory/add', '{\"dto\":{\"itemName\":\"口罩\",\"category\":\"医疗用品\",\"unit\":\"个\",\"quantity\":10,\"warningQuantity\":5}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-05 17:09:50');
INSERT INTO `t_operation_log` VALUES (131, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":1,\"mealType\":\"lunch\",\"dishes\":\"鸿门宴\",\"image\":\"http://169.254.156.225:8079/files/a628a80b959e4e4e891b31581ed6d344_20260505171015.png\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-05 17:10:17');
INSERT INTO `t_operation_log` VALUES (132, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":9,\"facility\":\"灯\",\"problem\":\"灯坏了\",\"reporterId\":9}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 8, 1, NULL, '2026-05-05 17:14:01');
INSERT INTO `t_operation_log` VALUES (133, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 1, 1, NULL, '2026-05-05 17:14:27');
INSERT INTO `t_operation_log` VALUES (134, '维修管理', '接单处理', 'PUT', '/api/repair/handle/9', '{\"id\":9,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-05 17:14:43');
INSERT INTO `t_operation_log` VALUES (135, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-05 17:16:58');
INSERT INTO `t_operation_log` VALUES (136, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 1, NULL, '2026-05-05 17:18:56');
INSERT INTO `t_operation_log` VALUES (137, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/11', '{\"id\":11}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 15, 1, NULL, '2026-05-05 17:42:11');
INSERT INTO `t_operation_log` VALUES (138, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 36, 1, NULL, '2026-05-05 18:49:12');
INSERT INTO `t_operation_log` VALUES (139, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-05 19:06:53');
INSERT INTO `t_operation_log` VALUES (140, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-05 19:20:59');
INSERT INTO `t_operation_log` VALUES (141, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 1, NULL, '2026-05-05 19:33:54');
INSERT INTO `t_operation_log` VALUES (142, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"billNo\":\"BILL20260505170639376\",\"elderId\":9,\"billType\":\"meal\",\"amount\":200,\"billMonth\":\"2026-05\",\"status\":1,\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 9, 1, NULL, '2026-05-05 19:41:04');
INSERT INTO `t_operation_log` VALUES (143, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/12', '{\"id\":12}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 5, 1, NULL, '2026-05-05 19:41:19');
INSERT INTO `t_operation_log` VALUES (144, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 156, 1, NULL, '2026-05-06 22:20:56');
INSERT INTO `t_operation_log` VALUES (145, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 119, 1, NULL, '2026-05-07 21:56:25');
INSERT INTO `t_operation_log` VALUES (146, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":9,\"billType\":\"bed\",\"amount\":1000,\"billMonth\":\"\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 52, 1, NULL, '2026-05-07 21:56:40');
INSERT INTO `t_operation_log` VALUES (147, '费用账单', '删除账单', 'DELETE', '/api/bill/13', '{\"id\":13}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 47, 1, NULL, '2026-05-07 21:56:51');
INSERT INTO `t_operation_log` VALUES (148, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":9,\"billType\":\"meal\",\"amount\":100,\"billMonth\":\"2026-05\",\"remark\":\"欠钱不还\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 40, 1, NULL, '2026-05-07 21:58:13');
INSERT INTO `t_operation_log` VALUES (149, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/14', '{\"id\":14}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 9, 1, NULL, '2026-05-07 21:58:40');
INSERT INTO `t_operation_log` VALUES (150, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-07 22:16:53');
INSERT INTO `t_operation_log` VALUES (151, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":9,\"billType\":\"other\",\"amount\":100000,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 44, 1, NULL, '2026-05-07 22:17:05');
INSERT INTO `t_operation_log` VALUES (152, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/15', '{\"id\":15}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 8, 1, NULL, '2026-05-07 22:17:11');
INSERT INTO `t_operation_log` VALUES (153, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":9,\"billType\":\"bed\",\"amount\":1,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 45, 1, NULL, '2026-05-07 22:30:23');
INSERT INTO `t_operation_log` VALUES (154, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/9', '{\"id\":9}', NULL, 1, 'admin', 'admin', '127.0.0.1', 49, 0, '该老人有1笔未缴费账单，请先结清费用', '2026-05-07 22:30:28');
INSERT INTO `t_operation_log` VALUES (155, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 4, 1, NULL, '2026-05-07 22:35:50');
INSERT INTO `t_operation_log` VALUES (156, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-07 22:40:53');
INSERT INTO `t_operation_log` VALUES (157, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-07 22:46:45');
INSERT INTO `t_operation_log` VALUES (158, '费用账单', '导出账单报表', 'GET', '/api/bill/export', '{\"dto\":{\"elderName\":\"\",\"billType\":\"\",\"billMonth\":\"\",\"pageNum\":1,\"pageSize\":10}}', '{\"code\":1,\"data\":[{\"id\":16,\"billNo\":\"BILL20260507223022973\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":1.00,\"billMonth\":\"2026-05\",\"status\":0,\"statusText\":\"未缴\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:30:23\"},{\"id\":15,\"billNo\":\"BILL20260507221705091\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"other\",\"billTypeText\":\"其他\",\"amount\":100000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 22:17:11\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:17:05\"},{\"id\":14,\"billNo\":\"BILL20260507215812807\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":100.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 21:58:40\",\"remark\":\"欠钱不还\",\"createTime\":\"2026-05-07 21:58:13\"},{\"id\":12,\"billNo\":\"BILL20260505194103238\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":200.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-05 19:41:19\",\"remark\":\"\",\"createTime\":\"2026-05-05 19:41:04\"},{\"id\":11,\"billNo\":\"BILL20260505170639376\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":4000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-05 17:42:10\",\"remark\":\"\",\"createTime\":\"2026-05-05 17:06:40\"}]}', 1, 'admin', 'admin', '127.0.0.1', 14, 1, NULL, '2026-05-07 22:47:18');
INSERT INTO `t_operation_log` VALUES (159, '库存管理', '物资出库', 'POST', '/api/inventory/stock-out/15', '{\"note\":\"\",\"quantity\":6,\"id\":15}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 22, 1, NULL, '2026-05-07 22:52:21');
INSERT INTO `t_operation_log` VALUES (160, '用户管理', '更新用户状态', 'PUT', '/api/user/status/1', '{\"id\":1,\"status\":0}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 19, 1, NULL, '2026-05-07 22:56:34');
INSERT INTO `t_operation_log` VALUES (161, '用户管理', '更新用户状态', 'PUT', '/api/user/status/1', '{\"id\":1,\"status\":1}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 49, 1, NULL, '2026-05-07 22:56:43');
INSERT INTO `t_operation_log` VALUES (162, '用户管理', '新增用户', 'POST', '/api/user/add', '{\"dto\":{\"username\":\"nurse1\",\"password\":\"123456\",\"nickname\":\"1111\",\"avatar\":\"\",\"phone\":\"1111\",\"role\":\"logistics\",\"status\":1}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 9, 0, '用户名已存在', '2026-05-07 23:01:16');
INSERT INTO `t_operation_log` VALUES (163, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-07 23:25:53');
INSERT INTO `t_operation_log` VALUES (164, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 105, 1, NULL, '2026-05-08 11:30:48');
INSERT INTO `t_operation_log` VALUES (165, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 16, 1, NULL, '2026-05-08 13:04:42');
INSERT INTO `t_operation_log` VALUES (166, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 0, 1, NULL, '2026-05-08 13:05:29');
INSERT INTO `t_operation_log` VALUES (167, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-08 14:03:43');
INSERT INTO `t_operation_log` VALUES (168, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"一起来吃屎\",\"content\":\"发\",\"image\":\"\",\"startTime\":\"2026-05-26 00:00:00\",\"endTime\":\"2026-05-27 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 16, 1, NULL, '2026-05-08 14:04:03');
INSERT INTO `t_operation_log` VALUES (169, '活动公告', '删除活动', 'DELETE', '/api/activity/18', '{\"id\":18}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 12, 1, NULL, '2026-05-08 14:04:06');
INSERT INTO `t_operation_log` VALUES (170, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-05-08 14:08:28');
INSERT INTO `t_operation_log` VALUES (171, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 17, 1, NULL, '2026-05-08 16:46:11');
INSERT INTO `t_operation_log` VALUES (172, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 147, 1, NULL, '2026-05-09 13:45:25');
INSERT INTO `t_operation_log` VALUES (173, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-09\",\"bloodPressure\":\"111/11\",\"heartRate\":111,\"bloodSugar\":11,\"temperature\":35,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 18, 1, NULL, '2026-05-09 13:45:59');
INSERT INTO `t_operation_log` VALUES (174, '健康管理', '新增用药记录', 'POST', '/api/health-record/medication', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-09\",\"medicineName\":\"11\",\"dosage\":\"1111\",\"frequency\":\"11\",\"note\":\"1\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 20, 1, NULL, '2026-05-09 13:47:45');
INSERT INTO `t_operation_log` VALUES (175, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 2, 1, NULL, '2026-05-09 13:49:53');
INSERT INTO `t_operation_log` VALUES (176, '健康管理', '新增护理记录', 'POST', '/api/health-record/care', '{\"dto\":{\"elderId\":9,\"recordDate\":\"2026-05-09\",\"careContent\":\"然后哈人\",\"careType\":\"rehab\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 8, 1, NULL, '2026-05-09 13:50:03');
INSERT INTO `t_operation_log` VALUES (177, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-09 13:50:57');
INSERT INTO `t_operation_log` VALUES (178, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-09 14:27:25');
INSERT INTO `t_operation_log` VALUES (179, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 2, 1, NULL, '2026-05-09 14:27:56');
INSERT INTO `t_operation_log` VALUES (180, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-09 14:28:18');
INSERT INTO `t_operation_log` VALUES (181, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 99, 1, NULL, '2026-05-14 16:12:21');
INSERT INTO `t_operation_log` VALUES (182, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 3, 1, NULL, '2026-05-14 16:12:31');
INSERT INTO `t_operation_log` VALUES (183, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-14 16:12:40');
INSERT INTO `t_operation_log` VALUES (184, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-14 16:12:50');
INSERT INTO `t_operation_log` VALUES (185, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-14 16:13:21');
INSERT INTO `t_operation_log` VALUES (186, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 2, 1, NULL, '2026-05-14 16:13:37');
INSERT INTO `t_operation_log` VALUES (187, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":9,\"facility\":\"床板\",\"problem\":\"破洞了\",\"reporterId\":9}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 17, 1, NULL, '2026-05-14 16:15:17');
INSERT INTO `t_operation_log` VALUES (188, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 16:15:39');
INSERT INTO `t_operation_log` VALUES (189, '维修管理', '接单处理', 'PUT', '/api/repair/handle/10', '{\"id\":10,\"handleNote\":\"你别管\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 9, 1, NULL, '2026-05-14 16:16:09');
INSERT INTO `t_operation_log` VALUES (190, '维修管理', '完成维修', 'PUT', '/api/repair/finish/10', '{\"id\":10,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 16:16:13');
INSERT INTO `t_operation_log` VALUES (191, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"1\",\"content\":\"1\",\"image\":\"\",\"startTime\":\"2026-05-16 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\",\"status\":0}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 7, 1, NULL, '2026-05-14 16:17:30');
INSERT INTO `t_operation_log` VALUES (192, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"222\",\"content\":\"222\",\"image\":\"\",\"startTime\":\"2026-05-16 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:21:49');
INSERT INTO `t_operation_log` VALUES (193, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-14 16:25:05');
INSERT INTO `t_operation_log` VALUES (194, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"1111111\",\"content\":\"11111111\",\"image\":\"\",\"startTime\":\"2026-05-16 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:25:19');
INSERT INTO `t_operation_log` VALUES (195, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-14 16:31:47');
INSERT INTO `t_operation_log` VALUES (196, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"666\",\"content\":\"666\",\"image\":\"\",\"startTime\":\"2026-05-17 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:32:01');
INSERT INTO `t_operation_log` VALUES (197, '活动公告', '下架活动', 'PUT', '/api/activity/offline/22', '{\"id\":22}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 16:32:09');
INSERT INTO `t_operation_log` VALUES (198, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"888\",\"content\":\"888\",\"image\":\"\",\"startTime\":\"2026-05-20 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:36:25');
INSERT INTO `t_operation_log` VALUES (199, '活动公告', '下架活动', 'PUT', '/api/activity/offline/23', '{\"id\":23}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 16:36:30');
INSERT INTO `t_operation_log` VALUES (200, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-14 16:36:47');
INSERT INTO `t_operation_log` VALUES (201, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"000\",\"content\":\"00\",\"image\":\"\",\"startTime\":\"2026-05-19 00:00:00\",\"endTime\":\"2026-05-15 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 4, 1, NULL, '2026-05-14 16:36:59');
INSERT INTO `t_operation_log` VALUES (202, '活动公告', '下架活动', 'PUT', '/api/activity/offline/24', '{\"id\":24}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:38:20');
INSERT INTO `t_operation_log` VALUES (203, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"9\",\"content\":\"9\",\"image\":\"\",\"startTime\":\"2026-05-27 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 4, 1, NULL, '2026-05-14 16:38:31');
INSERT INTO `t_operation_log` VALUES (204, '活动公告', '下架活动', 'PUT', '/api/activity/offline/25', '{\"id\":25}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:38:34');
INSERT INTO `t_operation_log` VALUES (205, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"0000\",\"content\":\"0000\",\"image\":\"\",\"startTime\":\"2026-05-28 00:00:00\",\"endTime\":\"2026-05-15 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:38:52');
INSERT INTO `t_operation_log` VALUES (206, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 1, 1, NULL, '2026-05-14 16:45:45');
INSERT INTO `t_operation_log` VALUES (207, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"7777\",\"content\":\"777\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-15 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 4, 1, NULL, '2026-05-14 16:45:55');
INSERT INTO `t_operation_log` VALUES (208, '活动公告', '下架活动', 'PUT', '/api/activity/offline/27', '{\"id\":27}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 16:46:04');
INSERT INTO `t_operation_log` VALUES (209, '活动公告', '下架活动', 'PUT', '/api/activity/offline/26', '{\"id\":26}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 4, 1, NULL, '2026-05-14 16:46:06');
INSERT INTO `t_operation_log` VALUES (210, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 87, 1, NULL, '2026-05-14 16:46:50');
INSERT INTO `t_operation_log` VALUES (211, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"777\",\"content\":\"77777\",\"image\":\"\",\"startTime\":\"2026-05-22 00:00:00\",\"endTime\":\"2026-05-15 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 10, 1, NULL, '2026-05-14 16:47:00');
INSERT INTO `t_operation_log` VALUES (212, '活动公告', '下架活动', 'PUT', '/api/activity/offline/28', '{\"id\":28}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 7, 1, NULL, '2026-05-14 16:47:03');
INSERT INTO `t_operation_log` VALUES (213, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 101, 1, NULL, '2026-05-14 16:58:44');
INSERT INTO `t_operation_log` VALUES (214, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"3333\",\"content\":\"333\",\"image\":\"\",\"startTime\":\"2026-05-30 00:00:00\",\"endTime\":\"2026-05-15 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 11, 1, NULL, '2026-05-14 16:58:54');
INSERT INTO `t_operation_log` VALUES (215, '活动公告', '下架活动', 'PUT', '/api/activity/offline/29', '{\"id\":29}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 8, 1, NULL, '2026-05-14 16:58:56');
INSERT INTO `t_operation_log` VALUES (216, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 3, 1, NULL, '2026-05-14 16:59:24');
INSERT INTO `t_operation_log` VALUES (217, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"3333\",\"content\":\"3333\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-21 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 11, 1, NULL, '2026-05-14 16:59:38');
INSERT INTO `t_operation_log` VALUES (218, '活动公告', '下架活动', 'PUT', '/api/activity/offline/30', '{\"id\":30}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 8, 1, NULL, '2026-05-14 16:59:40');
INSERT INTO `t_operation_log` VALUES (219, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-14 17:02:13');
INSERT INTO `t_operation_log` VALUES (220, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"11111\",\"content\":\"11111\",\"image\":\"\",\"startTime\":\"2026-05-28 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 17:02:24');
INSERT INTO `t_operation_log` VALUES (221, '活动公告', '下架活动', 'PUT', '/api/activity/offline/31', '{\"id\":31}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 17:02:27');
INSERT INTO `t_operation_log` VALUES (222, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"88888\",\"content\":\"77777777\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-14 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 17:03:18');
INSERT INTO `t_operation_log` VALUES (223, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"00000\",\"content\":\"00000000\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-19 00:00:00\"}}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 5, 0, '结束时间必须晚于开始时间', '2026-05-14 17:04:06');
INSERT INTO `t_operation_log` VALUES (224, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"00000\",\"content\":\"00000000\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-19 00:00:00\"}}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 1, 0, '结束时间必须晚于开始时间', '2026-05-14 17:04:06');
INSERT INTO `t_operation_log` VALUES (225, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"00000\",\"content\":\"00000000\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-19 00:00:00\"}}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 1, 0, '结束时间必须晚于开始时间', '2026-05-14 17:04:07');
INSERT INTO `t_operation_log` VALUES (226, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 16, 1, NULL, '2026-05-14 17:04:48');
INSERT INTO `t_operation_log` VALUES (227, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 98, 1, NULL, '2026-05-14 17:08:12');
INSERT INTO `t_operation_log` VALUES (228, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":80,\"idCard\":\"1\",\"phone\":\"1\",\"avatar\":\"\",\"roomId\":10,\"checkInDate\":\"2026-05-14\",\"familyName\":\"刘博\",\"familyPhone\":\"1\",\"familyRelation\":\"儿子\",\"emergencyName\":\"李剑东\",\"emergencyPhone\":\"1\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 26, 1, NULL, '2026-05-14 17:09:11');
INSERT INTO `t_operation_log` VALUES (229, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 81, 1, NULL, '2026-05-14 17:09:51');
INSERT INTO `t_operation_log` VALUES (230, '老人档案', '删除老人', 'DELETE', '/api/elder/10', '{\"id\":10}', NULL, 1, 'admin', 'admin', '127.0.0.1', 7, 0, '在住老人无法删除，请先办理退住', '2026-05-14 17:09:59');
INSERT INTO `t_operation_log` VALUES (231, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/10', '{\"id\":10}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 29, 1, NULL, '2026-05-14 17:10:04');
INSERT INTO `t_operation_log` VALUES (232, '老人档案', '删除老人', 'DELETE', '/api/elder/10', '{\"id\":10}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 9, 1, NULL, '2026-05-14 17:10:05');
INSERT INTO `t_operation_log` VALUES (233, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 6, 0, '房间不存在', '2026-05-14 17:10:10');
INSERT INTO `t_operation_log` VALUES (234, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"\",\"phone\":\"\",\"avatar\":\"\",\"roomId\":10,\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 12, 1, NULL, '2026-05-14 17:10:15');
INSERT INTO `t_operation_log` VALUES (235, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/11', '{\"id\":11}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 11, 1, NULL, '2026-05-14 17:10:23');
INSERT INTO `t_operation_log` VALUES (236, '老人档案', '删除老人', 'DELETE', '/api/elder/11', '{\"id\":11}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 6, 1, NULL, '2026-05-14 17:10:24');
INSERT INTO `t_operation_log` VALUES (237, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 88, 1, NULL, '2026-05-14 17:14:02');
INSERT INTO `t_operation_log` VALUES (238, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 4, 1, NULL, '2026-05-14 17:14:11');
INSERT INTO `t_operation_log` VALUES (239, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 10, 0, '身份证号不能为空', '2026-05-14 17:14:19');
INSERT INTO `t_operation_log` VALUES (240, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"q\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 0, '身份证号必须是18位', '2026-05-14 17:14:24');
INSERT INTO `t_operation_log` VALUES (241, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"11\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 0, '身份证号必须是18位', '2026-05-14 17:14:29');
INSERT INTO `t_operation_log` VALUES (242, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 1, 0, '联系电话不能为空', '2026-05-14 17:14:36');
INSERT INTO `t_operation_log` VALUES (243, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"1111111111\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 4, 0, '手机号必须是11位', '2026-05-14 17:14:43');
INSERT INTO `t_operation_log` VALUES (244, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 0, '房间不存在', '2026-05-14 17:14:45');
INSERT INTO `t_operation_log` VALUES (245, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"z\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":10,\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 16, 1, NULL, '2026-05-14 17:14:49');
INSERT INTO `t_operation_log` VALUES (246, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-14 17:16:22');
INSERT INTO `t_operation_log` VALUES (247, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/12', '{\"id\":12}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 32, 1, NULL, '2026-05-14 17:18:39');
INSERT INTO `t_operation_log` VALUES (248, '老人档案', '删除老人', 'DELETE', '/api/elder/12', '{\"id\":12}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 11, 1, NULL, '2026-05-14 17:18:40');
INSERT INTO `t_operation_log` VALUES (249, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"\",\"gender\":1,\"age\":70,\"idCard\":\"1111111\",\"phone\":\"\",\"avatar\":\"\",\"status\":1,\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 0, '姓名不能为空', '2026-05-14 17:18:45');
INSERT INTO `t_operation_log` VALUES (250, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":80,\"idCard\":\"1111111\",\"phone\":\"\",\"avatar\":\"\",\"status\":1,\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 0, '身份证号必须是18位', '2026-05-14 17:18:56');
INSERT INTO `t_operation_log` VALUES (251, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":80,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":10,\"checkInDate\":\"2026-05-14\",\"status\":1,\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 11, 1, NULL, '2026-05-14 17:19:12');
INSERT INTO `t_operation_log` VALUES (252, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 16, 1, NULL, '2026-05-14 17:21:39');
INSERT INTO `t_operation_log` VALUES (253, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"\",\"gender\":1,\"age\":70,\"idCard\":\"\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 10, 0, '姓名不能为空', '2026-05-14 17:33:16');
INSERT INTO `t_operation_log` VALUES (254, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 15, 1, NULL, '2026-05-14 17:33:28');
INSERT INTO `t_operation_log` VALUES (255, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":13,\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 9, 1, NULL, '2026-05-14 17:33:37');
INSERT INTO `t_operation_log` VALUES (256, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 17:33:54');
INSERT INTO `t_operation_log` VALUES (257, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"bloodSugar\":11,\"temperature\":45,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 8, 1, NULL, '2026-05-14 17:34:12');
INSERT INTO `t_operation_log` VALUES (258, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"bloodSugar\":11,\"temperature\":44,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 17:34:17');
INSERT INTO `t_operation_log` VALUES (259, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"bloodSugar\":11,\"temperature\":44,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 4, 1, NULL, '2026-05-14 17:34:29');
INSERT INTO `t_operation_log` VALUES (260, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-14 17:34:57');
INSERT INTO `t_operation_log` VALUES (261, '用户管理', '新增用户', 'POST', '/api/user/add', '{\"dto\":{\"username\":\"nurse1\",\"password\":\"123456\",\"nickname\":\"护理3\",\"avatar\":\"\",\"phone\":\"\",\"role\":\"nurse\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 9, 0, '用户名已存在', '2026-05-14 18:04:06');
INSERT INTO `t_operation_log` VALUES (262, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"liubo\",\"password\":\"******\"}', NULL, 6, 'liubo', 'logistics', '127.0.0.1', 14, 1, NULL, '2026-05-14 18:06:24');
INSERT INTO `t_operation_log` VALUES (263, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"跳楼活动\",\"content\":\"看谁先跳下去\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-20 00:00:00\"}}', NULL, 6, 'liubo', 'logistics', '127.0.0.1', 2, 0, '结束时间必须晚于开始时间', '2026-05-14 18:07:08');
INSERT INTO `t_operation_log` VALUES (264, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"跳楼活动\",\"content\":\"看谁先跳下去\",\"image\":\"\",\"startTime\":\"2026-05-29 00:00:00\",\"endTime\":\"2026-05-20 00:00:00\"}}', NULL, 6, 'liubo', 'logistics', '127.0.0.1', 1, 0, '结束时间必须晚于开始时间', '2026-05-14 18:07:09');
INSERT INTO `t_operation_log` VALUES (265, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"跳楼活动\",\"content\":\"看谁先跳下去\",\"image\":\"\",\"startTime\":\"2026-05-15 00:00:00\",\"endTime\":\"2026-05-17 00:00:00\"}}', '{\"code\":1}', 6, 'liubo', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-14 18:07:18');
INSERT INTO `t_operation_log` VALUES (266, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/16', '{\"id\":16}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 7, 1, NULL, '2026-05-14 18:16:10');
INSERT INTO `t_operation_log` VALUES (267, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 3, 1, NULL, '2026-05-14 18:18:19');
INSERT INTO `t_operation_log` VALUES (268, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 85, 1, NULL, '2026-05-14 18:22:49');
INSERT INTO `t_operation_log` VALUES (269, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/13', '{\"id\":13}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 21, 1, NULL, '2026-05-14 18:26:24');
INSERT INTO `t_operation_log` VALUES (270, '老人档案', '删除老人', 'DELETE', '/api/elder/13', '{\"id\":13}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 10, 1, NULL, '2026-05-14 18:26:25');
INSERT INTO `t_operation_log` VALUES (271, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":27,\"checkInDate\":\"2026-05-14\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 26, 1, NULL, '2026-05-14 18:33:34');
INSERT INTO `t_operation_log` VALUES (272, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/14', '{\"id\":14}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 13, 1, NULL, '2026-05-14 18:33:43');
INSERT INTO `t_operation_log` VALUES (273, '老人档案', '删除老人', 'DELETE', '/api/elder/14', '{\"id\":14}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 9, 1, NULL, '2026-05-14 18:33:59');
INSERT INTO `t_operation_log` VALUES (274, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":27,\"checkInDate\":\"2026-05-14\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 8, 1, NULL, '2026-05-14 18:34:17');
INSERT INTO `t_operation_log` VALUES (275, '老人档案', '退住办理', 'PUT', '/api/elder/check-out/15', '{\"id\":15}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 8, 1, NULL, '2026-05-14 18:35:05');
INSERT INTO `t_operation_log` VALUES (276, '老人档案', '删除老人', 'DELETE', '/api/elder/15', '{\"id\":15}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-05-14 18:35:10');
INSERT INTO `t_operation_log` VALUES (277, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"checkInDate\":\"2026-05-14\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 4, 0, '房间不存在', '2026-05-14 18:35:26');
INSERT INTO `t_operation_log` VALUES (278, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"李广林\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111111\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":28,\"checkInDate\":\"2026-05-14\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 8, 1, NULL, '2026-05-14 18:36:19');
INSERT INTO `t_operation_log` VALUES (279, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":16,\"billType\":\"bed\",\"amount\":40000,\"billMonth\":\"2026-05\",\"remark\":\"特殊照顾\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 7, 1, NULL, '2026-05-14 18:37:14');
INSERT INTO `t_operation_log` VALUES (280, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 15, 1, NULL, '2026-05-14 18:38:32');
INSERT INTO `t_operation_log` VALUES (281, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/17', '{\"id\":17}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 13, 1, NULL, '2026-05-14 18:45:30');
INSERT INTO `t_operation_log` VALUES (282, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 16, 1, NULL, '2026-05-14 20:29:34');
INSERT INTO `t_operation_log` VALUES (283, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"bloodSugar\":11,\"temperature\":44,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 15, 1, NULL, '2026-05-14 20:35:09');
INSERT INTO `t_operation_log` VALUES (284, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":18,\"elderId\":9,\"recordType\":\"medication\",\"recordDate\":\"2026-05-09\",\"medicineName\":\"222\",\"dosage\":\"1111\",\"frequency\":\"11\",\"note\":\"1\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 20:35:26');
INSERT INTO `t_operation_log` VALUES (285, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":18,\"elderId\":9,\"recordType\":\"medication\",\"recordDate\":\"2026-05-09\",\"medicineName\":\"2222\",\"dosage\":\"1111\",\"frequency\":\"11\",\"note\":\"1\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 6, 1, NULL, '2026-05-14 20:35:30');
INSERT INTO `t_operation_log` VALUES (286, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":19,\"elderId\":9,\"recordType\":\"care\",\"recordDate\":\"2026-05-09\",\"careContent\":\"aaa\",\"careType\":\"rehab\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 20:35:39');
INSERT INTO `t_operation_log` VALUES (287, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":180,\"bloodSugar\":11,\"temperature\":45,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 6, 1, NULL, '2026-05-14 20:35:48');
INSERT INTO `t_operation_log` VALUES (288, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":40,\"bloodSugar\":11,\"temperature\":45,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 20:35:53');
INSERT INTO `t_operation_log` VALUES (289, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":20,\"elderId\":13,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"\",\"heartRate\":46,\"bloodSugar\":11,\"temperature\":45,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 20:36:00');
INSERT INTO `t_operation_log` VALUES (290, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":17,\"elderId\":9,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-09\",\"bloodPressure\":\"111/11\",\"heartRate\":111,\"bloodSugar\":4,\"temperature\":35,\"weight\":20,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 5, 1, NULL, '2026-05-14 20:36:06');
INSERT INTO `t_operation_log` VALUES (291, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 134, 1, NULL, '2026-05-14 22:50:01');
INSERT INTO `t_operation_log` VALUES (292, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 297, 1, NULL, '2026-05-14 22:58:08');
INSERT INTO `t_operation_log` VALUES (293, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":9,\"facility\":\"jhshdhsvgjchv\",\"problem\":\"hjesgfyghiewrhkergwsguoetrousuhf3advwtrgyuog\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 111, 1, NULL, '2026-05-14 23:04:38');
INSERT INTO `t_operation_log` VALUES (294, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 31, 1, NULL, '2026-05-14 23:05:36');
INSERT INTO `t_operation_log` VALUES (295, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":16,\"billType\":\"bed\",\"amount\":500000,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 116, 1, NULL, '2026-05-14 23:05:56');
INSERT INTO `t_operation_log` VALUES (296, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/18', '{\"id\":18}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 68, 1, NULL, '2026-05-14 23:06:02');
INSERT INTO `t_operation_log` VALUES (297, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":16,\"billType\":\"meal\",\"amount\":10000000,\"billMonth\":\"\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 111, 1, NULL, '2026-05-14 23:06:45');
INSERT INTO `t_operation_log` VALUES (298, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":28,\"facility\":\"auavfahghioavio;afhaof\",\"problem\":\"gfcgfhukdgilhvhdajvfhlioavfnhilafvniauhvailhfvnhiacfguafvbhuiadfjiuafiulacvfiulavchiufvbuilaf\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 84, 1, NULL, '2026-05-14 23:06:51');
INSERT INTO `t_operation_log` VALUES (299, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/19', '{\"id\":19}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 174, 1, NULL, '2026-05-14 23:07:01');
INSERT INTO `t_operation_log` VALUES (300, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/19', '{\"id\":19}', NULL, NULL, NULL, NULL, '127.0.0.1', 72, 0, '该账单已缴费', '2026-05-14 23:07:01');
INSERT INTO `t_operation_log` VALUES (301, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/19', '{\"id\":19}', NULL, NULL, NULL, NULL, '127.0.0.1', 122, 0, '该账单已缴费', '2026-05-14 23:07:01');
INSERT INTO `t_operation_log` VALUES (302, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 33, 1, NULL, '2026-05-14 23:07:13');
INSERT INTO `t_operation_log` VALUES (303, '维修管理', '接单处理', 'PUT', '/api/repair/handle/12', '{\"id\":12,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 56, 1, NULL, '2026-05-14 23:07:27');
INSERT INTO `t_operation_log` VALUES (304, '维修管理', '接单处理', 'PUT', '/api/repair/handle/11', '{\"id\":11,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 39, 1, NULL, '2026-05-14 23:07:30');
INSERT INTO `t_operation_log` VALUES (305, '维修管理', '完成维修', 'PUT', '/api/repair/finish/12', '{\"id\":12,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 86, 1, NULL, '2026-05-14 23:07:34');
INSERT INTO `t_operation_log` VALUES (306, '维修管理', '完成维修', 'PUT', '/api/repair/finish/11', '{\"id\":11,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 47, 1, NULL, '2026-05-14 23:07:37');
INSERT INTO `t_operation_log` VALUES (307, '维修管理', '删除维修记录', 'DELETE', '/api/repair/12', '{\"id\":12}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 67, 1, NULL, '2026-05-14 23:08:12');
INSERT INTO `t_operation_log` VALUES (308, '维修管理', '删除维修记录', 'DELETE', '/api/repair/11', '{\"id\":11}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 39, 1, NULL, '2026-05-14 23:08:14');
INSERT INTO `t_operation_log` VALUES (309, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":9,\"facility\":\"fvho9aygh-uge9ptw9dygjuiogjuo9dqwufguwghuaqgjcs\",\"problem\":\"qdfqef23ege23efdg1ewf32eqfeq\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 45, 1, NULL, '2026-05-14 23:09:51');
INSERT INTO `t_operation_log` VALUES (310, '维修管理', '删除维修记录', 'DELETE', '/api/repair/13', '{\"id\":13}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 54, 1, NULL, '2026-05-14 23:11:17');
INSERT INTO `t_operation_log` VALUES (311, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":9,\"facility\":\"1\",\"problem\":\"1\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 34, 1, NULL, '2026-05-14 23:11:37');
INSERT INTO `t_operation_log` VALUES (312, '维修管理', '删除维修记录', 'DELETE', '/api/repair/14', '{\"id\":14}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 60, 1, NULL, '2026-05-14 23:11:48');
INSERT INTO `t_operation_log` VALUES (313, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 7, 1, NULL, '2026-05-14 23:19:30');
INSERT INTO `t_operation_log` VALUES (314, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 12, 1, NULL, '2026-05-14 23:20:26');
INSERT INTO `t_operation_log` VALUES (315, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"111\",\"password\":\"******\"}', NULL, 7, '111', 'nurse', '127.0.0.1', 12, 1, NULL, '2026-05-14 23:21:13');
INSERT INTO `t_operation_log` VALUES (316, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":16,\"recordDate\":\"2026-05-14\",\"bloodPressure\":\"44\",\"heartRate\":66,\"bloodSugar\":30,\"temperature\":35,\"weight\":44,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 37, 1, NULL, '2026-05-14 23:21:15');
INSERT INTO `t_operation_log` VALUES (317, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"111\",\"password\":\"******\"}', NULL, 7, '111', 'nurse', '127.0.0.1', 18, 1, NULL, '2026-05-14 23:23:37');
INSERT INTO `t_operation_log` VALUES (318, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 12, 1, NULL, '2026-05-14 23:24:44');
INSERT INTO `t_operation_log` VALUES (319, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 20, 1, NULL, '2026-05-14 23:25:40');
INSERT INTO `t_operation_log` VALUES (320, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 14, 1, NULL, '2026-05-14 23:28:36');
INSERT INTO `t_operation_log` VALUES (321, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 227, 1, NULL, '2026-05-14 23:42:05');
INSERT INTO `t_operation_log` VALUES (322, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 8, 1, NULL, '2026-05-14 23:42:15');
INSERT INTO `t_operation_log` VALUES (323, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-14 23:45:14');
INSERT INTO `t_operation_log` VALUES (324, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 5, 1, NULL, '2026-05-14 23:45:25');
INSERT INTO `t_operation_log` VALUES (325, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":18,\"elderId\":9,\"recordType\":\"medication\",\"recordDate\":\"2026-05-09\",\"medicineName\":\"222\",\"dosage\":\"1111\",\"frequency\":\"11\",\"note\":\"1\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 42, 1, NULL, '2026-05-14 23:45:48');
INSERT INTO `t_operation_log` VALUES (326, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":19,\"elderId\":9,\"recordType\":\"care\",\"recordDate\":\"2026-05-09\",\"careContent\":\"aa\",\"careType\":\"rehab\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 50, 1, NULL, '2026-05-14 23:46:02');
INSERT INTO `t_operation_log` VALUES (327, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"111\",\"password\":\"******\"}', NULL, 7, '111', 'nurse', '127.0.0.1', 6, 1, NULL, '2026-05-14 23:46:15');
INSERT INTO `t_operation_log` VALUES (328, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-14 23:46:33');
INSERT INTO `t_operation_log` VALUES (329, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 5, 1, NULL, '2026-05-14 23:48:48');
INSERT INTO `t_operation_log` VALUES (330, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 129, 1, NULL, '2026-05-15 10:42:26');
INSERT INTO `t_operation_log` VALUES (331, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 4, 1, NULL, '2026-05-15 10:42:34');
INSERT INTO `t_operation_log` VALUES (332, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-15 10:43:26');
INSERT INTO `t_operation_log` VALUES (333, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-15 10:43:36');
INSERT INTO `t_operation_log` VALUES (334, '健康管理', '删除健康记录', 'DELETE', '/api/health-record/20', '{\"id\":20}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 16, 1, NULL, '2026-05-15 10:44:04');
INSERT INTO `t_operation_log` VALUES (335, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":16,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-15\",\"bloodPressure\":\"444\",\"heartRate\":180,\"bloodSugar\":30,\"temperature\":45,\"weight\":300,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 23, 1, NULL, '2026-05-15 10:44:19');
INSERT INTO `t_operation_log` VALUES (336, '健康管理', '新增用药记录', 'POST', '/api/health-record/medication', '{\"dto\":{\"elderId\":16,\"recordDate\":\"2026-05-15\",\"medicineName\":\"伟哥\",\"dosage\":\"100mg\",\"frequency\":\"一小时一次\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 17, 1, NULL, '2026-05-15 10:44:52');
INSERT INTO `t_operation_log` VALUES (337, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":22,\"elderId\":16,\"recordType\":\"checkup\",\"recordDate\":\"2026-05-15\",\"bloodPressure\":\"11\",\"heartRate\":180,\"bloodSugar\":30,\"temperature\":45,\"weight\":300,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 21, 1, NULL, '2026-05-15 10:53:10');
INSERT INTO `t_operation_log` VALUES (338, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":23,\"elderId\":16,\"recordType\":\"medication\",\"recordDate\":\"2026-05-15\",\"medicineName\":\"伟哥\",\"dosage\":\"100mg\",\"frequency\":\"一小时一次\",\"note\":\"放养\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 8, 1, NULL, '2026-05-15 10:53:22');
INSERT INTO `t_operation_log` VALUES (339, '健康管理', '更新健康记录', 'PUT', '/api/health-record/update', '{\"dto\":{\"id\":19,\"elderId\":9,\"recordType\":\"care\",\"recordDate\":\"2026-05-09\",\"careContent\":\"aa\",\"careType\":\"daily\",\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 18, 1, NULL, '2026-05-15 10:53:38');
INSERT INTO `t_operation_log` VALUES (340, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 22, 1, NULL, '2026-05-15 10:56:25');
INSERT INTO `t_operation_log` VALUES (341, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"答辩\",\"content\":\"毕业答辩，只答不辩，疯狂道歉\",\"image\":\"http://169.254.156.225:8079/files/5438508b3b24480c9c1eebd0116d74b1_20260515105922.png\",\"startTime\":\"2026-05-15 00:00:00\",\"endTime\":\"2026-05-16 00:00:00\",\"status\":0}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 9, 1, NULL, '2026-05-15 11:00:10');
INSERT INTO `t_operation_log` VALUES (342, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":1,\"mealType\":\"breakfast\",\"dishes\":\"包子稀饭馒头\",\"image\":\"http://169.254.156.225:8079/files/46eecacaa11744249765f86fed824589_20260515110220.jpg\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 7, 1, NULL, '2026-05-15 11:02:26');
INSERT INTO `t_operation_log` VALUES (343, '餐饮管理', '更新菜单', 'PUT', '/api/menu/update', '{\"dto\":{\"id\":16,\"weekDay\":1,\"mealType\":\"lunch\",\"dishes\":\"鸿门宴1\",\"image\":\"http://169.254.156.225:8079/files/a628a80b959e4e4e891b31581ed6d344_20260505171015.png\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 18, 1, NULL, '2026-05-15 11:04:49');
INSERT INTO `t_operation_log` VALUES (344, '餐饮管理', '更新菜单', 'PUT', '/api/menu/update', '{\"dto\":{\"id\":16,\"weekDay\":1,\"mealType\":\"lunch\",\"dishes\":\"鸿门宴1\",\"image\":\"http://169.254.156.225:8079/files/a628a80b959e4e4e891b31581ed6d344_20260505171015.png\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-15 11:04:52');
INSERT INTO `t_operation_log` VALUES (345, '餐饮管理', '更新菜单', 'PUT', '/api/menu/update', '{\"dto\":{\"id\":16,\"weekDay\":1,\"mealType\":\"lunch\",\"dishes\":\"鸿门宴\",\"image\":\"http://169.254.156.225:8079/files/a628a80b959e4e4e891b31581ed6d344_20260505171015.png\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 9, 1, NULL, '2026-05-15 11:05:08');
INSERT INTO `t_operation_log` VALUES (346, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 4, 1, NULL, '2026-05-15 11:05:45');
INSERT INTO `t_operation_log` VALUES (347, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 3, 1, NULL, '2026-05-15 11:07:18');
INSERT INTO `t_operation_log` VALUES (348, '库存管理', '新增物资', 'POST', '/api/inventory/add', '{\"dto\":{\"itemName\":\"牛奶\",\"category\":\"食品\",\"unit\":\"箱\",\"quantity\":10,\"warningQuantity\":7}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 18, 1, NULL, '2026-05-15 11:09:30');
INSERT INTO `t_operation_log` VALUES (349, '库存管理', '更新物资', 'PUT', '/api/inventory/update', '{\"dto\":{\"id\":17,\"itemName\":\"牛奶\",\"category\":\"食品\",\"unit\":\"箱\",\"quantity\":10,\"warningQuantity\":8,\"recordType\":\"stock\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 18, 1, NULL, '2026-05-15 11:09:38');
INSERT INTO `t_operation_log` VALUES (350, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":28,\"facility\":\"水龙头\",\"problem\":\"爆了\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 29, 1, NULL, '2026-05-15 11:14:06');
INSERT INTO `t_operation_log` VALUES (351, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-15 11:14:26');
INSERT INTO `t_operation_log` VALUES (352, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 2, 1, NULL, '2026-05-15 11:16:01');
INSERT INTO `t_operation_log` VALUES (353, '费用账单', '删除账单', 'DELETE', '/api/bill/19', '{\"id\":19}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 24, 1, NULL, '2026-05-15 11:16:21');
INSERT INTO `t_operation_log` VALUES (354, '费用账单', '导出账单报表', 'GET', '/api/bill/export', '{\"dto\":{\"elderName\":\"\",\"billType\":\"\",\"billMonth\":\"\",\"pageNum\":1,\"pageSize\":10}}', '{\"code\":1,\"data\":[{\"id\":18,\"billNo\":\"BILL20260514230555262\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":500000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 23:06:02\",\"remark\":\"\",\"createTime\":\"2026-05-14 23:05:55\"},{\"id\":17,\"billNo\":\"BILL20260514183713704\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":40000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 18:45:30\",\"remark\":\"特殊照顾\",\"createTime\":\"2026-05-14 18:37:14\"},{\"id\":16,\"billNo\":\"BILL20260507223022973\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":1.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 18:16:10\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:30:23\"},{\"id\":15,\"billNo\":\"BILL20260507221705091\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"other\",\"billTypeText\":\"其他\",\"amount\":100000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 22:17:11\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:17:05\"},{\"id\":14,\"billNo\":\"BILL20260507215812807\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":100.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 21:58:40\",\"remark\":\"欠钱不还\",\"createTime\":\"2026-05-07 21:58:13\"},{\"id\":12,\"billNo\":\"BILL20260505194103238\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":200.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-05 19:41:19\",\"remark\":\"\",\"createTime\":\"2026-05-05 19:41:04\"},{\"id\":11,\"billNo\":\"BILL20260505170639376\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":4000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-05 17:42:10\",\"remark\":\"\",\"createTime\":\"2026-05-05 17:06:40\"}]}', 1, 'admin', 'admin', '127.0.0.1', 16, 1, NULL, '2026-05-15 11:16:25');
INSERT INTO `t_operation_log` VALUES (355, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-15 11:21:12');
INSERT INTO `t_operation_log` VALUES (356, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":6,\"mealType\":\"breakfast\",\"dishes\":\"垃圾食品\",\"image\":\"http://169.254.156.225:8079/files/ae0f352146c64817b658557d68f53d6a_20260515112255.jpg\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 17, 1, NULL, '2026-05-15 11:22:57');
INSERT INTO `t_operation_log` VALUES (357, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":6,\"mealType\":\"lunch\",\"dishes\":\"海鲜\",\"image\":\"http://169.254.156.225:8079/files/53f631f40329444493657c451e5dabeb_20260515112310.jpg\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 15, 1, NULL, '2026-05-15 11:23:14');
INSERT INTO `t_operation_log` VALUES (358, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":5,\"mealType\":\"dinner\",\"dishes\":\"牛排\",\"image\":\"http://169.254.156.225:8079/files/664ea38bb3684332acb68dc5486f3cd7_20260515112353.jpg\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 5, 1, NULL, '2026-05-15 11:24:00');
INSERT INTO `t_operation_log` VALUES (359, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":5,\"mealType\":\"breakfast\",\"dishes\":\"包子馒头稀饭\",\"image\":\"http://169.254.156.225:8079/files/f00ffe65ce8e47afb40a4e0836cc075f_20260515112414.jpg\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 16, 1, NULL, '2026-05-15 11:24:27');
INSERT INTO `t_operation_log` VALUES (360, '餐饮管理', '新增菜单', 'POST', '/api/menu/add', '{\"dto\":{\"weekDay\":5,\"mealType\":\"breakfast\",\"dishes\":\"包子稀饭\",\"image\":\"\",\"note\":\"\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 14, 1, NULL, '2026-05-15 11:24:35');
INSERT INTO `t_operation_log` VALUES (361, '餐饮管理', '删除菜单', 'DELETE', '/api/menu/22', '{\"id\":22}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 28, 1, NULL, '2026-05-15 11:27:44');
INSERT INTO `t_operation_log` VALUES (362, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 21, 1, NULL, '2026-05-15 11:28:10');
INSERT INTO `t_operation_log` VALUES (363, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 146, 1, NULL, '2026-05-16 09:03:20');
INSERT INTO `t_operation_log` VALUES (364, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":16,\"billType\":\"meal\",\"amount\":500,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 31, 1, NULL, '2026-05-16 09:04:17');
INSERT INTO `t_operation_log` VALUES (365, '个人中心', '修改密码', 'POST', '/api/user/password', '{\"dto\":{\"oldPassword\":\"123456\",\"newPassword\":\"111111\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 20, 1, NULL, '2026-05-16 09:09:29');
INSERT INTO `t_operation_log` VALUES (366, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 8, 1, NULL, '2026-05-16 09:09:42');
INSERT INTO `t_operation_log` VALUES (367, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 3, 1, NULL, '2026-05-16 09:54:48');
INSERT INTO `t_operation_log` VALUES (368, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 4, 1, NULL, '2026-05-16 09:55:22');
INSERT INTO `t_operation_log` VALUES (369, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 311, 1, NULL, '2026-05-16 13:04:20');
INSERT INTO `t_operation_log` VALUES (370, '用户管理', '更新用户状态', 'PUT', '/api/user/status/7', '{\"id\":7,\"status\":0}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 62, 1, NULL, '2026-05-16 13:05:26');
INSERT INTO `t_operation_log` VALUES (371, '用户管理', '更新用户状态', 'PUT', '/api/user/status/7', '{\"id\":7,\"status\":1}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 53, 1, NULL, '2026-05-16 13:05:28');
INSERT INTO `t_operation_log` VALUES (372, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"\",\"gender\":1,\"age\":70,\"idCard\":\"\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 62, 0, '姓名不能为空', '2026-05-16 13:05:48');
INSERT INTO `t_operation_log` VALUES (373, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"zzs\",\"gender\":1,\"age\":70,\"idCard\":\"111111111111111112\",\"phone\":\"\",\"avatar\":\"\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 7, 0, '联系电话不能为空', '2026-05-16 13:06:21');
INSERT INTO `t_operation_log` VALUES (374, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":28,\"facility\":\"床\",\"problem\":\"异响\",\"reporterId\":16}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 61, 1, NULL, '2026-05-16 13:08:00');
INSERT INTO `t_operation_log` VALUES (375, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 9, 1, NULL, '2026-05-16 13:08:45');
INSERT INTO `t_operation_log` VALUES (376, '维修管理', '接单处理', 'PUT', '/api/repair/handle/16', '{\"id\":16,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 54, 1, NULL, '2026-05-16 13:09:02');
INSERT INTO `t_operation_log` VALUES (377, '维修管理', '完成维修', 'PUT', '/api/repair/finish/16', '{\"id\":16,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 18, 1, NULL, '2026-05-16 13:09:22');
INSERT INTO `t_operation_log` VALUES (378, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 6, 1, NULL, '2026-05-16 13:09:58');
INSERT INTO `t_operation_log` VALUES (379, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":16,\"billType\":\"care\",\"amount\":100,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 61, 1, NULL, '2026-05-16 13:11:15');
INSERT INTO `t_operation_log` VALUES (380, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/21', '{\"id\":21}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 55, 1, NULL, '2026-05-16 13:11:32');
INSERT INTO `t_operation_log` VALUES (381, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 7, 1, NULL, '2026-05-16 13:12:19');
INSERT INTO `t_operation_log` VALUES (382, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":16,\"recordDate\":\"2026-05-16\",\"bloodPressure\":\"11/1\",\"heartRate\":180,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 30, 1, NULL, '2026-05-16 13:13:16');
INSERT INTO `t_operation_log` VALUES (383, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 6, 1, NULL, '2026-05-16 13:13:42');
INSERT INTO `t_operation_log` VALUES (384, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 156, 1, NULL, '2026-05-19 11:37:00');
INSERT INTO `t_operation_log` VALUES (385, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 3, 1, NULL, '2026-05-19 11:38:59');
INSERT INTO `t_operation_log` VALUES (386, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 0, 1, NULL, '2026-05-19 11:40:01');
INSERT INTO `t_operation_log` VALUES (387, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"admin\",\"password\":\"******\"}', NULL, 1, 'admin', 'admin', '127.0.0.1', 175, 1, NULL, '2026-05-21 14:38:42');
INSERT INTO `t_operation_log` VALUES (388, '用户管理', '更新用户状态', 'PUT', '/api/user/status/6', '{\"id\":6,\"status\":0}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 53, 1, NULL, '2026-05-21 14:39:50');
INSERT INTO `t_operation_log` VALUES (389, '用户管理', '新增用户', 'POST', '/api/user/add', '{\"dto\":{\"username\":\"wangwang\",\"password\":\"111111\",\"nickname\":\"旺旺\",\"avatar\":\"\",\"phone\":\"11111111111\",\"role\":\"logistics\",\"status\":1}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 11, 1, NULL, '2026-05-21 14:41:02');
INSERT INTO `t_operation_log` VALUES (390, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"黎明\",\"gender\":1,\"age\":88,\"idCard\":\"2222\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":25,\"checkInDate\":\"2026-05-21\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', NULL, 1, 'admin', 'admin', '127.0.0.1', 11, 0, '身份证号必须是18位', '2026-05-21 14:42:15');
INSERT INTO `t_operation_log` VALUES (391, '老人档案', '入住登记', 'POST', '/api/elder/check-in', '{\"dto\":{\"name\":\"黎明\",\"gender\":1,\"age\":88,\"idCard\":\"333333333333333333\",\"phone\":\"11111111111\",\"avatar\":\"\",\"roomId\":25,\"checkInDate\":\"2026-05-21\",\"familyName\":\"\",\"familyPhone\":\"\",\"familyRelation\":\"\",\"emergencyName\":\"\",\"emergencyPhone\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 58, 1, NULL, '2026-05-21 14:42:23');
INSERT INTO `t_operation_log` VALUES (392, '费用账单', '导出账单报表', 'GET', '/api/bill/export', '{\"dto\":{\"elderName\":\"\",\"billType\":\"\",\"billMonth\":\"\",\"pageNum\":1,\"pageSize\":10}}', '{\"code\":1,\"data\":[{\"id\":21,\"billNo\":\"BILL20260516131114736\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"care\",\"billTypeText\":\"护理费\",\"amount\":100.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-16 13:11:32\",\"remark\":\"\",\"createTime\":\"2026-05-16 13:11:15\"},{\"id\":20,\"billNo\":\"BILL20260516090417259\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":500.00,\"billMonth\":\"2026-05\",\"status\":0,\"statusText\":\"未缴\",\"remark\":\"\",\"createTime\":\"2026-05-16 09:04:17\"},{\"id\":18,\"billNo\":\"BILL20260514230555262\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":500000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 23:06:02\",\"remark\":\"\",\"createTime\":\"2026-05-14 23:05:55\"},{\"id\":17,\"billNo\":\"BILL20260514183713704\",\"elderId\":16,\"elderName\":\"李广林\",\"roomInfo\":\"101-2床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":40000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 18:45:30\",\"remark\":\"特殊照顾\",\"createTime\":\"2026-05-14 18:37:14\"},{\"id\":16,\"billNo\":\"BILL20260507223022973\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"bed\",\"billTypeText\":\"床位费\",\"amount\":1.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-14 18:16:10\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:30:23\"},{\"id\":15,\"billNo\":\"BILL20260507221705091\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"other\",\"billTypeText\":\"其他\",\"amount\":100000.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 22:17:11\",\"remark\":\"\",\"createTime\":\"2026-05-07 22:17:05\"},{\"id\":14,\"billNo\":\"BILL20260507215812807\",\"elderId\":9,\"elderName\":\"王中王\",\"roomInfo\":\"101-1床\",\"billType\":\"meal\",\"billTypeText\":\"餐饮费\",\"amount\":100.00,\"billMonth\":\"2026-05\",\"status\":1,\"statusText\":\"已缴\",\"payTime\":\"2026-05-07 21:58:40\",\"remark\":\"欠钱不还\",\"createTime\":\"2026-05-07 21:58:13\"},{\"id\":12,\"billNo\":\"BILL20260505194103238\",\"elderId\":9...', 1, 'admin', 'admin', '127.0.0.1', 32, 1, NULL, '2026-05-21 14:43:08');
INSERT INTO `t_operation_log` VALUES (393, '费用账单', '新增账单', 'POST', '/api/bill/add', '{\"dto\":{\"elderId\":17,\"billType\":\"bed\",\"amount\":2000,\"billMonth\":\"2026-05\",\"remark\":\"\"}}', '{\"code\":1}', 1, 'admin', 'admin', '127.0.0.1', 16, 1, NULL, '2026-05-21 14:43:32');
INSERT INTO `t_operation_log` VALUES (394, '费用账单', '缴费登记', 'PUT', '/api/bill/pay/20', '{\"id\":20}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 41, 1, NULL, '2026-05-21 14:46:11');
INSERT INTO `t_operation_log` VALUES (395, '维修管理', '报修登记', 'POST', '/api/repair/add', '{\"dto\":{\"roomId\":28,\"facility\":\"管道\",\"problem\":\"漏\",\"reporterId\":16}}', '{\"code\":1}', NULL, NULL, NULL, '127.0.0.1', 11, 1, NULL, '2026-05-21 14:46:42');
INSERT INTO `t_operation_log` VALUES (396, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"logistics1\",\"password\":\"******\"}', NULL, 4, 'logistics1', 'logistics', '127.0.0.1', 2, 1, NULL, '2026-05-21 14:47:09');
INSERT INTO `t_operation_log` VALUES (397, '活动公告', '发布活动', 'POST', '/api/activity/add', '{\"dto\":{\"title\":\"看书活动\",\"content\":\"看书\",\"image\":\"\",\"startTime\":\"2026-05-21 00:00:00\",\"endTime\":\"2026-05-22 00:00:00\"}}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 47, 1, NULL, '2026-05-21 14:48:02');
INSERT INTO `t_operation_log` VALUES (398, '维修管理', '接单处理', 'PUT', '/api/repair/handle/17', '{\"id\":17,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 9, 1, NULL, '2026-05-21 14:48:19');
INSERT INTO `t_operation_log` VALUES (399, '维修管理', '完成维修', 'PUT', '/api/repair/finish/17', '{\"id\":17,\"handleNote\":\"\"}', '{\"code\":1}', 4, 'logistics1', 'logistics', '127.0.0.1', 44, 1, NULL, '2026-05-21 14:48:36');
INSERT INTO `t_operation_log` VALUES (400, '系统登录', '用户登录', 'POST', '/api/user/login', '{\"username\":\"nurse1\",\"password\":\"******\"}', NULL, 2, 'nurse1', 'nurse', '127.0.0.1', 4, 1, NULL, '2026-05-21 14:48:55');
INSERT INTO `t_operation_log` VALUES (401, '健康管理', '新增体检记录', 'POST', '/api/health-record/checkup', '{\"dto\":{\"elderId\":17,\"recordDate\":\"2026-05-21\",\"bloodPressure\":\"140/90\",\"heartRate\":180,\"bloodSugar\":30,\"temperature\":45,\"weight\":300,\"note\":\"\"}}', '{\"code\":1}', 2, 'nurse1', 'nurse', '127.0.0.1', 45, 1, NULL, '2026-05-21 14:49:46');

-- ----------------------------
-- Table structure for t_repair
-- ----------------------------
DROP TABLE IF EXISTS `t_repair`;
CREATE TABLE `t_repair`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `room_id` bigint NULL DEFAULT NULL COMMENT '房间ID',
  `facility` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '设施名称',
  `problem` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '问题描述',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '问题图片',
  `reporter_id` bigint NULL DEFAULT NULL COMMENT '报修人ID',
  `handler_id` bigint NULL DEFAULT NULL COMMENT '处理人ID',
  `status` int NOT NULL DEFAULT 0 COMMENT '状态：0-待处理，1-处理中，2-已完成',
  `handle_note` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '处理记录',
  `handle_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_repair_room`(`room_id` ASC) USING BTREE,
  INDEX `idx_repair_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '维修记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_repair
-- ----------------------------
INSERT INTO `t_repair` VALUES (9, 9, '灯', '灯坏了', NULL, 9, 4, 1, '', '2026-05-05 17:14:43', NULL, 0, '2026-05-05 17:14:01', '2026-05-05 17:14:01');
INSERT INTO `t_repair` VALUES (10, 9, '床板', '破洞了', NULL, 9, 4, 2, '', '2026-05-14 16:16:09', '2026-05-14 16:16:13', 0, '2026-05-14 16:15:17', '2026-05-14 16:15:17');
INSERT INTO `t_repair` VALUES (11, 9, 'jhshdhsvgjchv', 'hjesgfyghiewrhkergwsguoetrousuhf3advwtrgyuog', NULL, 16, 4, 2, '', '2026-05-14 23:07:30', '2026-05-14 23:07:37', 1, '2026-05-14 23:04:38', '2026-05-14 23:08:14');
INSERT INTO `t_repair` VALUES (12, 28, 'auavfahghioavio;afhaof', 'gfcgfhukdgilhvhdajvfhlioavfnhilafvniauhvailhfvnhiacfguafvbhuiadfjiuafiulacvfiulavchiufvbuilaf', NULL, 16, 4, 2, '', '2026-05-14 23:07:27', '2026-05-14 23:07:34', 1, '2026-05-14 23:06:51', '2026-05-14 23:08:12');
INSERT INTO `t_repair` VALUES (13, 9, 'fvho9aygh-uge9ptw9dygjuiogjuo9dqwufguwghuaqgjcs', 'qdfqef23ege23efdg1ewf32eqfeq', NULL, 16, NULL, 0, NULL, NULL, NULL, 1, '2026-05-14 23:09:51', '2026-05-14 23:11:17');
INSERT INTO `t_repair` VALUES (14, 9, '1', '1', NULL, 16, NULL, 0, NULL, NULL, NULL, 1, '2026-05-14 23:11:37', '2026-05-14 23:11:48');
INSERT INTO `t_repair` VALUES (15, 28, '水龙头', '爆了', NULL, 16, NULL, 0, NULL, NULL, NULL, 0, '2026-05-15 11:14:06', '2026-05-15 11:14:06');
INSERT INTO `t_repair` VALUES (16, 28, '床', '异响', NULL, 16, 4, 2, '', '2026-05-16 13:09:02', '2026-05-16 13:09:22', 0, '2026-05-16 13:08:00', '2026-05-16 13:08:00');
INSERT INTO `t_repair` VALUES (17, 28, '管道', '漏', NULL, 16, 4, 2, '', '2026-05-21 14:48:19', '2026-05-21 14:48:36', 0, '2026-05-21 14:46:42', '2026-05-21 14:46:42');

-- ----------------------------
-- Table structure for t_room
-- ----------------------------
DROP TABLE IF EXISTS `t_room`;
CREATE TABLE `t_room`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `room_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '房间号',
  `bed_no` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '床位号',
  `floor` int NULL DEFAULT NULL COMMENT '楼层',
  `room_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '房间类型：single-单人间，double-双人间，multi-多人间',
  `status` int NOT NULL DEFAULT 0 COMMENT '状态：0-空床，1-入住，2-维修中',
  `facilities` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '房间设施描述',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '床位价格（月）',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '房间床位表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_room
-- ----------------------------
INSERT INTO `t_room` VALUES (9, '101', '1', 1, 'double', 1, '独立卫浴', 4000.00, 0, '2026-05-05 17:04:36', '2026-05-05 17:04:36');
INSERT INTO `t_room` VALUES (11, '220', '1', 2, 'multi', 0, '电视', 2000.00, 0, '2026-05-05 17:05:28', '2026-05-05 17:05:28');
INSERT INTO `t_room` VALUES (12, '101', '1', 1, 'single', 0, '', 2000.00, 1, '2026-05-14 17:35:08', '2026-05-14 17:35:20');
INSERT INTO `t_room` VALUES (13, '101', '1', 1, 'multi', 0, '', 2000.00, 1, '2026-05-14 17:48:07', '2026-05-14 17:48:20');
INSERT INTO `t_room` VALUES (14, '101', '1', 1, 'multi', 0, '', 2000.00, 1, '2026-05-14 17:48:41', '2026-05-14 17:48:45');
INSERT INTO `t_room` VALUES (15, '202', '', 1, 'single', 0, '', 2000.00, 1, '2026-05-14 17:49:53', '2026-05-14 17:50:21');
INSERT INTO `t_room` VALUES (16, '202', '1', 1, 'double', 0, '', 2000.00, 1, '2026-05-14 17:50:29', '2026-05-14 17:51:03');
INSERT INTO `t_room` VALUES (17, '202', '', 1, 'multi', 0, '', 2000.00, 1, '2026-05-14 17:50:57', '2026-05-14 17:51:01');
INSERT INTO `t_room` VALUES (18, '220', '', 1, 'double', 0, '', 2000.00, 1, '2026-05-14 17:51:16', '2026-05-14 17:51:21');
INSERT INTO `t_room` VALUES (19, '102', '1', 1, 'single', 0, '', 5000.00, 0, '2026-05-14 17:59:54', '2026-05-14 17:59:54');
INSERT INTO `t_room` VALUES (20, '103', '1', 1, 'double', 0, '', 2000.00, 0, '2026-05-14 18:00:17', '2026-05-14 18:00:17');
INSERT INTO `t_room` VALUES (21, '103', '2', 1, 'double', 0, '', 2000.00, 0, '2026-05-14 18:01:27', '2026-05-14 18:01:27');
INSERT INTO `t_room` VALUES (22, '220', '2', 2, 'multi', 0, '', 2000.00, 0, '2026-05-14 18:02:03', '2026-05-14 18:02:03');
INSERT INTO `t_room` VALUES (23, '220', '3', 2, 'multi', 0, '', 2000.00, 0, '2026-05-14 18:02:14', '2026-05-14 18:02:14');
INSERT INTO `t_room` VALUES (24, '220', '4', 2, 'multi', 0, '', 2000.00, 0, '2026-05-14 18:02:21', '2026-05-14 18:02:21');
INSERT INTO `t_room` VALUES (25, '104', '2', 1, 'double', 1, '', 2000.00, 0, '2026-05-14 18:19:19', '2026-05-14 18:19:19');
INSERT INTO `t_room` VALUES (26, '104', '1', 1, 'double', 0, '', 2000.00, 0, '2026-05-14 18:19:42', '2026-05-14 18:19:42');
INSERT INTO `t_room` VALUES (28, '101', '2', 1, 'double', 1, '特殊照顾', 40000.00, 0, '2026-05-14 18:35:39', '2026-05-14 18:35:39');

-- ----------------------------
-- Table structure for t_user
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `role` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'nurse' COMMENT '角色：admin-管理员，nurse-护理员，logistics-后勤员',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
  `deleted` int NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE,
  INDEX `idx_user_username`(`username` ASC) USING BTREE,
  INDEX `idx_user_role`(`role` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_user
-- ----------------------------
INSERT INTO `t_user` VALUES (1, 'admin', '111111', '系统管理员', 'http://127.0.0.1:8079/files/avatar1.jpg', '13800000001', 'admin', 1, 0, '2026-01-21 13:05:11', '2026-01-21 13:05:11');
INSERT INTO `t_user` VALUES (2, 'nurse1', '123456', '护理员张三三', 'http://169.254.156.225:8079/files/276ae25522064fe3a162917854957793_20260505170326.png', '13800000000', 'nurse', 1, 0, '2026-01-21 13:05:11', '2026-01-21 13:05:11');
INSERT INTO `t_user` VALUES (3, 'nurse2', '123456', '护理员李四', 'http://127.0.0.1:8079/files/avatar3.jpg', '13800000003', 'nurse', 1, 0, '2026-01-21 13:05:11', '2026-01-21 13:05:11');
INSERT INTO `t_user` VALUES (4, 'logistics1', '123456', '后勤员王五', 'http://127.0.0.1:8079/files/avatar4.jpg', '13800000005', 'logistics', 1, 0, '2026-01-21 13:05:11', '2026-01-21 13:05:11');
INSERT INTO `t_user` VALUES (5, 'logistics2', '123456', '后勤员赵六', 'http://127.0.0.1:8079/files/avatar5.jpg', '13800000005', 'logistics', 1, 0, '2026-01-21 13:05:11', '2026-01-21 13:05:11');
INSERT INTO `t_user` VALUES (6, 'liubo', '123456', '后勤员刘博', NULL, '2', 'logistics', 0, 0, '2026-05-14 18:06:20', '2026-05-14 18:06:20');
INSERT INTO `t_user` VALUES (7, '111', '12345678', 'xxx', NULL, '11111111111', 'nurse', 1, 0, '2026-05-14 23:21:07', '2026-05-14 23:21:07');
INSERT INTO `t_user` VALUES (8, 'wangwang', '111111', '旺旺', '', '11111111111', 'logistics', 1, 0, '2026-05-21 14:41:02', '2026-05-21 14:41:02');

SET FOREIGN_KEY_CHECKS = 1;
