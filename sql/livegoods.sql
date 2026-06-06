/*
 Navicat Premium Data Transfer

 Source Server         : mysql
 Source Server Type    : MySQL
 Source Server Version : 80018
 Source Host           : localhost:3306
 Source Schema         : livegoods

 Target Server Type    : MySQL
 Target Server Version : 80018
 File Encoding         : 65001

 Date: 18/09/2023 16:18:33
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for lg_banner
-- ----------------------------
DROP TABLE IF EXISTS `lg_banner`;
CREATE TABLE `lg_banner`  (
  `id` bigint(20) NOT NULL,
  `url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片地址，不包括Nginx服务器地址',
  `sort` int(11) NULL DEFAULT NULL COMMENT '显示排序',
  `visible` tinyint(4) NULL DEFAULT NULL COMMENT '是否在首页展示',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for lg_feedback
-- ----------------------------
DROP TABLE IF EXISTS `lg_feedback`;
CREATE TABLE `lg_feedback`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `comment` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '评论内容',
  `star` int(11) NULL DEFAULT 0 COMMENT '评论分数',
  `username` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '评论人手机号',
  `house_id` bigint(20) NULL DEFAULT NULL COMMENT '房屋主键',
  `order_id` bigint(20) NULL DEFAULT NULL COMMENT '订单主键',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lg_feedback
-- ----------------------------
INSERT INTO `lg_feedback` VALUES (1, '便宜，装修好', 5, '13512344321', 1, 1);
INSERT INTO `lg_feedback` VALUES (2, '装修不错，有点小贵', 4, '13512344322', 1, 2);
INSERT INTO `lg_feedback` VALUES (3, '太贵了，消费不起', 2, '13512344323', 1, 3);
INSERT INTO `lg_feedback` VALUES (4, '贵，卫生差，漏水', 1, '13512344324', 1, 4);
INSERT INTO `lg_feedback` VALUES (5, '还不错', 4, '13512344325', 1, 5);
INSERT INTO `lg_feedback` VALUES (6, '贵，卫生差', 2, '13512344326', 1, 6);
INSERT INTO `lg_feedback` VALUES (7, '很不错的房子，很便宜', 5, '13512344327', 1, 7);
INSERT INTO `lg_feedback` VALUES (8, '一般般，没有迪拜7星好', 3, '13512344328', 1, 8);
INSERT INTO `lg_feedback` VALUES (9, '挺不错的房子', 5, '13512344329', 1, 9);
INSERT INTO `lg_feedback` VALUES (10, '住不起，租不起，瞧不起穷人', 0, '13512344320', 1, 10);

-- ----------------------------
-- Table structure for lg_house
-- ----------------------------
DROP TABLE IF EXISTS `lg_house`;
CREATE TABLE `lg_house`  (
  `id` bigint(20) NOT NULL,
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '房屋标题',
  `rent_type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租赁方式',
  `price` bigint(20) NULL DEFAULT NULL COMMENT '租赁价格',
  `house_type` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '房屋面积',
  `info` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '房屋特性，JSON数据结构 {type,years,level,style,orientation}',
  `imgs` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '多张图片，每张图片使用逗号分隔',
  `city` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '城市',
  `buy_time` datetime(0) NULL DEFAULT NULL COMMENT '可预定时间',
  `buy` tinyint(4) NULL DEFAULT NULL COMMENT '是否已经预定,0 未预定 1已预定',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for lg_login_log
-- ----------------------------
DROP TABLE IF EXISTS `lg_login_log`;
CREATE TABLE `lg_login_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `phone` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '登录人唯一标记，手机号码',
  `login_type` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录方式：验证码|密码等',
  `login_result` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '登录结果：成功|失败|验证码过期等',
  `login_time` datetime(0) NULL DEFAULT NULL COMMENT '登录时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for lg_order
-- ----------------------------
DROP TABLE IF EXISTS `lg_order`;
CREATE TABLE `lg_order`  (
  `id` bigint(20) NOT NULL,
  `user_phone` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '预定人手机号',
  `house_id` bigint(20) NOT NULL COMMENT '房屋主键',
  `house_title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '房屋标题',
  `house_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '房屋类型，庭室-面积',
  `price` bigint(20) NULL DEFAULT NULL COMMENT '价格',
  `rent_type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租赁方式',
  `comment_state` tinyint(4) NULL DEFAULT NULL COMMENT '评论状态，0-未评论，2-已评论',
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for lg_product
-- ----------------------------
DROP TABLE IF EXISTS `lg_product`;
CREATE TABLE `lg_product`  (
  `id` bigint(20) NOT NULL COMMENT '主键编号',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标题',
  `img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片路径，不包含nginx地址',
  `city` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属城市',
  `sales` bigint(20) NULL DEFAULT NULL COMMENT '销量',
  `link` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '点击后跳转连接',
  `hot` tinyint(4) NULL DEFAULT NULL COMMENT '是否是热卖，0为不是热卖，1为热卖',
  `hot_sort` int(11) NULL DEFAULT NULL COMMENT '热卖排序',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;
