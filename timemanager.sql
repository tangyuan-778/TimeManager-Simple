/*
 Navicat MySQL Data Transfer

 Source Server         : 本机数据库
 Source Server Type    : MySQL
 Source Server Version : 50719
 Source Host           : localhost:3306
 Source Schema         : timemanager

 Target Server Type    : MySQL
 Target Server Version : 50719
 File Encoding         : 65001

 Date: 24/03/2022 15:47:32
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for tb_check
-- ----------------------------
DROP TABLE IF EXISTS `tb_check`;
CREATE TABLE `tb_check`  (
  `checkId` int(11) NOT NULL AUTO_INCREMENT,
  `id` int(11) NULL DEFAULT NULL,
  `checkName` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `checkType` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '1有提醒2无提醒',
  `alertHour` int(11) NULL DEFAULT NULL,
  `alertMinute` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`checkId`) USING BTREE,
  INDEX `userid_check`(`id`) USING BTREE,
  CONSTRAINT `userid_check` FOREIGN KEY (`id`) REFERENCES `tb_user` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_check
-- ----------------------------
INSERT INTO `tb_check` VALUES (1, 1, '起床', '2', NULL, NULL);
INSERT INTO `tb_check` VALUES (2, 1, '睡觉', '2', NULL, NULL);
INSERT INTO `tb_check` VALUES (3, 1, '背单词', '1', 8, 0);
INSERT INTO `tb_check` VALUES (4, 1, '公益林浇水', '1', 19, 15);
INSERT INTO `tb_check` VALUES (9, 1, '测试2', '1', 11, 10);
INSERT INTO `tb_check` VALUES (10, 1, '早安福大', '2', 0, 0);

-- ----------------------------
-- Table structure for tb_checkstatics
-- ----------------------------
DROP TABLE IF EXISTS `tb_checkstatics`;
CREATE TABLE `tb_checkstatics`  (
  `sId` int(11) NOT NULL AUTO_INCREMENT,
  `id` int(11) NULL DEFAULT NULL,
  `checkId` int(11) NULL DEFAULT NULL,
  `checkDate` date NULL DEFAULT NULL COMMENT '打卡日期',
  `checkTime` time NULL DEFAULT NULL COMMENT '打卡时间',
  PRIMARY KEY (`sId`) USING BTREE,
  INDEX `csid`(`id`) USING BTREE,
  INDEX `checkid`(`checkId`) USING BTREE,
  CONSTRAINT `checkid` FOREIGN KEY (`checkId`) REFERENCES `tb_check` (`checkId`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `csid` FOREIGN KEY (`id`) REFERENCES `tb_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_checkstatics
-- ----------------------------
INSERT INTO `tb_checkstatics` VALUES (1, 1, 1, '2022-03-18', '08:08:56');
INSERT INTO `tb_checkstatics` VALUES (2, 1, 2, '2022-03-17', '23:10:25');
INSERT INTO `tb_checkstatics` VALUES (3, 1, 3, '2022-03-18', '08:26:24');
INSERT INTO `tb_checkstatics` VALUES (4, 1, 1, '2022-03-20', '08:33:23');
INSERT INTO `tb_checkstatics` VALUES (5, 1, 3, '2022-03-20', '10:33:40');
INSERT INTO `tb_checkstatics` VALUES (6, 1, 4, '2022-03-20', '12:34:03');
INSERT INTO `tb_checkstatics` VALUES (7, 1, 1, '2022-03-21', '07:15:22');
INSERT INTO `tb_checkstatics` VALUES (8, 1, 3, '2022-03-21', '08:15:55');
INSERT INTO `tb_checkstatics` VALUES (9, 1, 10, '2022-03-21', '11:19:49');
INSERT INTO `tb_checkstatics` VALUES (10, 1, 4, '2022-03-22', '19:51:55');
INSERT INTO `tb_checkstatics` VALUES (11, 1, 9, '2022-03-22', '19:52:02');
INSERT INTO `tb_checkstatics` VALUES (12, 1, 10, '2022-03-23', '08:36:39');
INSERT INTO `tb_checkstatics` VALUES (13, 1, 3, '2022-03-23', '08:36:47');
INSERT INTO `tb_checkstatics` VALUES (15, 1, 4, '2022-03-23', '15:18:20');
INSERT INTO `tb_checkstatics` VALUES (16, 1, 9, '2022-03-23', '15:18:29');
INSERT INTO `tb_checkstatics` VALUES (17, 1, 3, '2022-03-24', '15:31:36');
INSERT INTO `tb_checkstatics` VALUES (18, 1, 4, '2022-03-24', '15:31:39');
INSERT INTO `tb_checkstatics` VALUES (19, 1, 10, '2022-03-24', '15:31:42');

-- ----------------------------
-- Table structure for tb_todo
-- ----------------------------
DROP TABLE IF EXISTS `tb_todo`;
CREATE TABLE `tb_todo`  (
  `todoId` int(11) NOT NULL AUTO_INCREMENT,
  `id` int(11) NULL DEFAULT NULL,
  `todoName` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `timeType` int(11) NULL DEFAULT NULL,
  `timeNum` int(11) NULL DEFAULT NULL,
  `setDay` int(11) NULL DEFAULT NULL COMMENT '如果是定目标，则有预计要达到的总时间',
  `setTime` int(255) NULL DEFAULT NULL,
  PRIMARY KEY (`todoId`) USING BTREE,
  INDEX `userid`(`id`) USING BTREE,
  CONSTRAINT `userid` FOREIGN KEY (`id`) REFERENCES `tb_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_todo
-- ----------------------------
INSERT INTO `tb_todo` VALUES (1, 1, '英语', 1, 25, 0, 0);
INSERT INTO `tb_todo` VALUES (3, 1, '写作', 2, 0, 0, 0);
INSERT INTO `tb_todo` VALUES (4, 2, '画画', 2, 0, 0, 0);
INSERT INTO `tb_todo` VALUES (5, 1, '计算机二级', 4, 0, 10, 600);
INSERT INTO `tb_todo` VALUES (6, 2, '线性代数', 1, 35, 0, 0);
INSERT INTO `tb_todo` VALUES (13, 1, '测试1', 1, 40, 0, 0);
INSERT INTO `tb_todo` VALUES (14, 1, '数学', 1, 25, 0, 0);

-- ----------------------------
-- Table structure for tb_todostatics
-- ----------------------------
DROP TABLE IF EXISTS `tb_todostatics`;
CREATE TABLE `tb_todostatics`  (
  `sId` int(11) NOT NULL AUTO_INCREMENT COMMENT '记录数据id',
  `id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `todoId` int(11) NULL DEFAULT NULL COMMENT '待办id',
  `todoDate` date NULL DEFAULT NULL COMMENT '进行日期 ',
  `startTime` time NULL DEFAULT NULL COMMENT '开始时间',
  `endTime` time NULL DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`sId`) USING BTREE,
  INDEX `todostaticid`(`id`) USING BTREE,
  CONSTRAINT `todostaticid` FOREIGN KEY (`id`) REFERENCES `tb_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_todostatics
-- ----------------------------
INSERT INTO `tb_todostatics` VALUES (1, 1, 1, '2022-03-20', '17:57:24', '18:57:30');
INSERT INTO `tb_todostatics` VALUES (2, 1, 3, '2022-03-20', '09:58:00', '11:10:04');
INSERT INTO `tb_todostatics` VALUES (3, 1, 1, '2022-03-21', '08:14:06', '08:30:10');
INSERT INTO `tb_todostatics` VALUES (4, 1, 3, '2022-03-21', '08:50:40', '09:14:32');
INSERT INTO `tb_todostatics` VALUES (5, 1, 3, '2022-03-21', '22:27:35', '22:29:29');
INSERT INTO `tb_todostatics` VALUES (6, 1, 3, '2022-03-22', '08:37:21', '08:44:40');
INSERT INTO `tb_todostatics` VALUES (7, 1, 1, '2022-03-22', '10:07:20', '10:22:00');
INSERT INTO `tb_todostatics` VALUES (8, 1, 13, '2022-03-23', '09:11:51', '09:22:34');
INSERT INTO `tb_todostatics` VALUES (10, 1, 1, '2022-03-23', '10:00:51', '10:03:42');
INSERT INTO `tb_todostatics` VALUES (12, 1, 14, '2022-03-23', '15:32:25', '15:38:39');
INSERT INTO `tb_todostatics` VALUES (13, 1, 3, '2022-03-23', '16:23:07', '16:28:49');
INSERT INTO `tb_todostatics` VALUES (14, 1, 1, '2022-03-24', '15:29:06', '15:31:24');
INSERT INTO `tb_todostatics` VALUES (15, 1, 3, '2022-03-24', '15:33:10', '15:35:21');

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `account` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `username` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `password` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `headImage` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `sign` varchar(60) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------
INSERT INTO `tb_user` VALUES (1, '15011112222', 'zhangsan', '123456', 'https://c-ssl.duitang.com/uploads/blog/202101/18/20210118140157_4ef6d.jpg', '小舟从此逝，江海寄余生。');
INSERT INTO `tb_user` VALUES (2, '13811112222', 'lisi', '123456', 'https://c-ssl.duitang.com/uploads/blog/202106/29/20210629124448_62356.jpeg', '人生如逆旅，我亦是行人。');
INSERT INTO `tb_user` VALUES (3, '15077778889', '乐', '654321', 'https://c-ssl.duitang.com/uploads/blog/202110/15/20211015163622_ade62.jpeg', '我不摘月亮');
INSERT INTO `tb_user` VALUES (4, '13011112222', '王五', '654321', 'https://hbimg.huabanimg.com/dcfb9f3edf7377111a683c8dfc57d137a010a4745fda-3veDeU_fw658/format/webp', '我是个测试');

-- ----------------------------
-- View structure for v_cs
-- ----------------------------
DROP VIEW IF EXISTS `v_cs`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `v_cs` AS select `tb_checkstatics`.`sId` AS `sId`,`tb_checkstatics`.`id` AS `id`,`tb_checkstatics`.`checkId` AS `checkId`,`tb_check`.`checkName` AS `checkName`,`tb_checkstatics`.`checkDate` AS `checkDate`,`tb_checkstatics`.`checkTime` AS `checkTime` from (`tb_checkstatics` left join `tb_check` on((`tb_checkstatics`.`checkId` = `tb_check`.`checkId`))) order by `tb_checkstatics`.`sId`;

-- ----------------------------
-- View structure for v_ts
-- ----------------------------
DROP VIEW IF EXISTS `v_ts`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `v_ts` AS select `tb_todostatics`.`sId` AS `sId`,`tb_todostatics`.`id` AS `id`,`tb_todostatics`.`todoId` AS `todoId`,`tb_todo`.`todoName` AS `todoName`,`tb_todostatics`.`todoDate` AS `todoDate`,`tb_todostatics`.`startTime` AS `startTime`,`tb_todostatics`.`endTime` AS `endTime` from (`tb_todostatics` left join `tb_todo` on((`tb_todostatics`.`todoId` = `tb_todo`.`todoId`))) order by `tb_todostatics`.`sId`;

SET FOREIGN_KEY_CHECKS = 1;
