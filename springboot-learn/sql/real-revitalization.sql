-- MySQL dump 10.13  Distrib 8.0.41, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: rueal_revitalization
-- ------------------------------------------------------
-- Server version	8.0.41

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `r_banner`
--

DROP TABLE IF EXISTS `r_banner`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_banner` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `banner_img` varchar(2000) NOT NULL COMMENT '轮播图图片地址（URL）',
  `create_user` varchar(255) NOT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='轮播图表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_banner`
--

/*!40000 ALTER TABLE `r_banner` DISABLE KEYS */;
INSERT INTO `r_banner` (`id`, `banner_img`, `create_user`, `create_time`) VALUES (2,'http://127.0.0.1:8080/banner/banner_04.jpg','管理员','2025-01-02 18:41:46'),(4,'http://127.0.0.1:8080/banner/banner_01.jpg','admin','2025-12-06 13:51:13'),(5,'http://127.0.0.1:8080/banner/banner_05.jpg','admin','2025-12-06 13:52:31'),(6,'http://127.0.0.1:8080/banner/banner_06.jpg','admin','2025-12-09 14:47:28'),(7,'http://127.0.0.1:8080/banner/banner_07.jpg','admin','2025-12-06 14:47:55'),(8,'http://127.0.0.1:8080/banner/banner_08.jpg','admin','2025-12-06 14:48:17');
/*!40000 ALTER TABLE `r_banner` ENABLE KEYS */;

--
-- Table structure for table `r_cart`
--

DROP TABLE IF EXISTS `r_cart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_cart` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) NOT NULL COMMENT '产品名称',
  `type` varchar(255) NOT NULL COMMENT '分类',
  `price` varchar(10) NOT NULL COMMENT '价格',
  `unit` varchar(4) NOT NULL COMMENT '单位',
  `user_id` int NOT NULL COMMENT '用户ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  `create_user` varchar(20) NOT NULL COMMENT '操作人',
  `status` int NOT NULL COMMENT '结算状态',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '操作时间',
  `update_user` varchar(20) NOT NULL COMMENT '操作人',
  `goods_id` int NOT NULL COMMENT '购买物品id',
  `pay_time` datetime DEFAULT NULL COMMENT '付款时间',
  `count` int NOT NULL COMMENT '数量',
  `image` varchar(255) DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_goods_id` (`goods_id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_cart`
--

/*!40000 ALTER TABLE `r_cart` DISABLE KEYS */;
INSERT INTO `r_cart` (`id`, `name`, `type`, `price`, `unit`, `user_id`, `create_time`, `create_user`, `status`, `update_time`, `update_user`, `goods_id`, `pay_time`, `count`, `image`) VALUES (17,'胡萝卜','蔬菜类','2','斤',71,'2025-12-20 15:44:10','nana',0,'2025-12-20 15:44:10','',5,NULL,1,'http://localhost:8080/api/1048591d-074c-4b31-8acb-c1173c8f5c3a.jpg'),(18,'魏县鸭梨','水果类','88','斤',71,'2025-12-20 15:44:12','nana',0,'2025-12-20 15:44:12','',9,NULL,1,'http://localhost:8080/api/9aeec8cc-c908-4fd2-8232-449859b08e97.jpg');
/*!40000 ALTER TABLE `r_cart` ENABLE KEYS */;

--
-- Table structure for table `r_categories`
--

DROP TABLE IF EXISTS `r_categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_categories` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `deleted` int NOT NULL DEFAULT '0' COMMENT '是否删除, 0否, 1是',
  `create_time` varchar(20) NOT NULL COMMENT '创建时间',
  `update_time` varchar(20) NOT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`),
  KEY `idx_deleted` (`deleted`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品分类表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_categories`
--

/*!40000 ALTER TABLE `r_categories` DISABLE KEYS */;
INSERT INTO `r_categories` (`id`, `name`, `deleted`, `create_time`, `update_time`) VALUES (1,'水果类',0,'2025-01-02 15:09:56','2025-01-02 15:09:56'),(2,'蔬菜类',0,'2025-01-02 15:10:05','2025-01-02 15:10:05'),(3,'豆类',0,'2025-01-02 15:10:16','2025-01-02 15:10:16'),(4,'肉类',0,'2025-01-02 15:10:31','2025-01-02 15:10:31'),(5,'蛋类',0,'2025-01-02 15:10:44','2025-01-02 15:10:44');
/*!40000 ALTER TABLE `r_categories` ENABLE KEYS */;

--
-- Table structure for table `r_order`
--

DROP TABLE IF EXISTS `r_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_id` varchar(50) NOT NULL COMMENT '订单编号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `name` varchar(255) DEFAULT NULL COMMENT '商品名称',
  `image` varchar(255) DEFAULT NULL COMMENT '图片地址',
  `count` int NOT NULL DEFAULT '0' COMMENT '数量',
  `price` varchar(20) NOT NULL COMMENT '单价',
  `unit` varchar(10) DEFAULT NULL COMMENT '单位',
  `link_user` varchar(255) DEFAULT NULL COMMENT '联系人姓名',
  `link_address` varchar(255) DEFAULT NULL COMMENT '联系地址',
  `link_phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `status` varchar(20) NOT NULL DEFAULT 'PENDING' COMMENT '订单状态',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  PRIMARY KEY (`id`),
  UNIQUE KEY `order_id` (`order_id`),
  KEY `idx_product_id` (`product_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_order`
--

/*!40000 ALTER TABLE `r_order` DISABLE KEYS */;
INSERT INTO `r_order` (`id`, `order_id`, `product_id`, `name`, `image`, `count`, `price`, `unit`, `link_user`, `link_address`, `link_phone`, `status`, `create_time`, `user_id`) VALUES (1,'712025121419249623',4,'西红柿','https://example.com/images/tomato.jpg',28,'3','斤','AA','天津市市辖区河东区小区','11111111111','0','2025-12-14 00:00:00',71),(2,'712025121419247102',5,'胡萝卜','https://example.com/images/carrot.jpg',2,'2','斤','AA','天津市市辖区河东区小区','11111111111','0','2025-12-14 00:00:00',71),(4,'712025121419249532',4,'西红柿','https://example.com/images/tomato.jpg',1,'3','斤','qq','河北省秦皇岛市山海关区xiaoq','11111111111','0','2025-12-14 00:00:00',71),(5,'712025121420507906',7,'鸡肉','https://example.com/images/chicken.jpg',10,'30','斤','AA','河北省邯郸市复兴区小区','1222','0','2025-12-14 00:00:00',71),(7,'712025121421100977',8,'鸡蛋','http://localhost:8080/api/3911e9b6-57d5-442a-a565-224428e883d9.jpg',2,'2','个','AAA钢铁','辽宁省抚顺市望花区小区','11112234566','0','2025-12-14 00:00:00',71),(8,'712025121421100227',22,'蚕豆','http://localhost:8080/api/b1b90232-f278-46da-bf94-7baf0c790f1a.jpg',150,'2.99','斤','AAA钢铁','辽宁省抚顺市望花区小区','11112234566','0','2025-12-14 00:00:00',71),(9,'712025121608586769',26,'草鱼','http://localhost:8080/api/6aeb52bc-e6bc-4297-bf8c-aed9db6d62f9.jpg',2,'11','33','AAA','北京市市辖区丰台区XIAOQ','111','0','2025-12-16 00:00:00',71),(11,'852025121609030435',4,'西红柿','http://localhost:8080/api/e8ac41cc-678e-4c75-8f4e-90339e9799b5.jpg',1,'3','斤','11','河北省秦皇岛市北戴河区小','111','0','2025-12-16 00:00:00',85),(12,'852025121609050904',8,'鸡蛋','http://localhost:8080/api/3911e9b6-57d5-442a-a565-224428e883d9.jpg',1,'2','个','AA','河北省邯郸市峰峰矿区XOAO','123','0','2025-12-16 00:00:00',85),(13,'712025122014063036',26,'草鱼','http://localhost:8080/api/6aeb52bc-e6bc-4297-bf8c-aed9db6d62f9.jpg',1,'11','33','AAA','北京市市辖区丰台区小区','1111111111','0','2025-12-16 00:00:00',71),(14,'712025122014067011',4,'西红柿','http://localhost:8080/api/e8ac41cc-678e-4c75-8f4e-90339e9799b5.jpg',3,'3','斤','AAA','北京市市辖区丰台区小区','1111111111','0','2025-12-20 00:00:00',71),(15,'712025122014079706',5,'胡萝卜','http://localhost:8080/api/1048591d-074c-4b31-8acb-c1173c8f5c3a.jpg',1,'2','斤','AA','山西省阳泉市郊区undefined','111','0','2025-12-20 00:00:00',71);
/*!40000 ALTER TABLE `r_order` ENABLE KEYS */;

--
-- Table structure for table `r_product_comment`
--

DROP TABLE IF EXISTS `r_product_comment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_product_comment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `pid` bigint NOT NULL COMMENT '商品ID',
  `name` varchar(255) NOT NULL COMMENT '用户名',
  `comment` text NOT NULL COMMENT '评论内容',
  `create_user` varchar(255) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_pid` (`pid`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品评论表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_product_comment`
--

/*!40000 ALTER TABLE `r_product_comment` DISABLE KEYS */;
/*!40000 ALTER TABLE `r_product_comment` ENABLE KEYS */;

--
-- Table structure for table `r_products`
--

DROP TABLE IF EXISTS `r_products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `r_products` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '农产品ID',
  `name` varchar(100) NOT NULL COMMENT '农产品名称',
  `price` varchar(10) NOT NULL COMMENT '农产品价格',
  `description` text COMMENT '农产品简介',
  `category` varchar(10) NOT NULL DEFAULT '水果类',
  `image_url` varchar(255) DEFAULT NULL COMMENT '图片地址',
  `producer` varchar(255) DEFAULT NULL COMMENT '产地',
  `unit` varchar(4) DEFAULT NULL COMMENT '单位',
  `sell_count` int DEFAULT '0' COMMENT '售卖数量',
  `content` text COMMENT '详细介绍',
  `stock` int NOT NULL DEFAULT '0' COMMENT '库存数量',
  `status` varchar(10) NOT NULL DEFAULT '0' COMMENT '商品是否下架 (0 否, 1 是)',
  `user_id` int DEFAULT NULL COMMENT '用户id',
  `create_user` varchar(20) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` int NOT NULL DEFAULT '0' COMMENT '是否删除, 0否, 1是',
  PRIMARY KEY (`id`),
  KEY `idx_category` (`category`),
  KEY `idx_status` (`status`),
  KEY `idx_deleted` (`deleted`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`),
  KEY `idx_update_time` (`update_time`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品信息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `r_products`
--

/*!40000 ALTER TABLE `r_products` DISABLE KEYS */;
INSERT INTO `r_products` (`id`, `name`, `price`, `description`, `category`, `image_url`, `producer`, `unit`, `sell_count`, `content`, `stock`, `status`, `user_id`, `create_user`, `create_time`, `update_time`, `deleted`) VALUES (1,'苹果','2.5','苹果是蔷薇科苹果属的一种植物，是一种常见的水果。苹果的果实呈圆形或椭圆形，果皮通常为红色、绿色或黄色，果肉多汁，味道甜美。','水果类','http://localhost:8080/api/7a6aeebf-c945-4707-9f37-a8fc9699e569.jpg','山东烟台','斤',100,'<p>新鲜采摘，口感清脆</p>',52,'0',1,'admin','2025-01-02 15:10:00','2025-01-02 15:10:00',0),(5,'胡萝卜','2','胡萝卜是一种常见的根菜，属于伞形科胡萝卜属。胡萝卜的根部呈长圆锥形或圆柱形，通常为橙色，也有紫色、红色、黄色和白色的品种。','蔬菜类','http://localhost:8080/api/1048591d-074c-4b31-8acb-c1173c8f5c3a.jpg','河南郑州','斤',70,'<p>富含β-胡萝卜素，有益健康</p>',497,'0',1,'admin','2025-01-02 15:10:00','2025-12-20 14:07:24',0),(6,'红豆','10','红豆是一种豆科植物的种子，常用于食品和药材。红豆的种子呈红色或深红色，形状较小且椭圆，口感细腻，有独特的清香。','豆类','http://localhost:8080/api/df6fe847-cff9-45c7-8290-0c664495271e.jpg','安徽合肥','斤',30,'<p>煮粥煲汤佳品</p>',200,'0',1,'admin','2025-01-02 15:10:00','2025-01-02 15:10:00',0),(7,'鸡肉','30','鸡是家禽的一种，广泛饲养于全球各地。鸡肉是重要的肉食品来源之一，鸡蛋也为人类提供了丰富的蛋白质。鸡被分为家禽，雌性称为母鸡，雄性称为公鸡，幼鸟称为小鸡。','肉类','http://localhost:8080/api/778ba2d7-568d-4a30-ac9e-64e1c271c439.jpg','山东青岛','斤',150,'<p>新鲜土鸡，肉质紧实</p>',290,'0',1,'admin','2025-01-02 15:10:00','2025-12-14 20:50:51',0),(8,'鸡蛋','2','鸡蛋是家禽（主要是鸡）的卵，是一种非常常见和重要的食品原料。鸡蛋的外壳通常为白色或褐色，内含蛋白和蛋黄。','蛋类','http://localhost:8080/api/3911e9b6-57d5-442a-a565-224428e883d9.jpg','江苏徐州','个',500,'<p>新鲜农家散养蛋</p>',997,'0',1,'admin','2025-01-02 15:10:00','2025-12-16 09:05:46',0),(9,'魏县鸭梨','88','魏县鸭梨，河北人的鸭梨','水果类','http://localhost:8080/api/9aeec8cc-c908-4fd2-8232-449859b08e97.jpg','河北邯郸','斤',20,'<p>皮薄多汁，香甜可口</p>',150,'0',1,'admin','2025-01-02 15:10:00','2025-01-02 15:10:00',0),(10,'大鸭梨','55','河北邯郸魏县大鸭梨很好吃！','水果类','http://localhost:8080/api/9191bef5-bde8-4061-89c2-dd0ab48bb5d6.jpg','河北邯郸','斤',15,'<p>本地特产，品质优良</p>',80,'0',1,'admin','2025-01-02 15:10:00','2025-01-02 15:10:00',0),(11,'小麦','123','全球三大粮食作物之一，是我国北方主粮，籽粒富含碳水化合物、蛋白质及 B 族维生素。磨粉后可制作馒头、面条、面包等主食，也可用于酿造、饲料加工，是保障粮食安全的核心作物。','蔬菜类','http://localhost:8080/api/d93a5a6b-3ea5-4a60-ad4d-dc07d7e3377c.png','未知','个',0,'<p>测试数据，勿用</p>',0,'0',1,'admin','2025-01-02 15:10:00','2025-12-16 08:32:55',0),(13,'小米','11','古称 “粟”，为我国传统杂粮，颗粒细小、色泽金黄，富含膳食纤维、钙、铁及优质蛋白。口感软糯，可熬粥、蒸饭或制作小米面食品，兼具养胃健脾的食疗价值，是健康饮食的常用食材。','蔬菜类','http://localhost:8080/api/2157b30f-c11a-43ba-acb4-938430370538.jpg','11','11',0,NULL,11,'0',0,NULL,'2025-12-02 15:30:27','2025-12-16 08:32:55',0),(14,'白菜','15','十字花科蔬菜，我国南北方广泛种植，叶片肥厚、口感清甜，富含维生素 C、膳食纤维及矿物质。适应性强、产量高，可炒食、炖煮、腌制（如泡菜、酸菜），是冬季主要蔬菜品种，兼具清热除烦、通利肠胃的功效。','蔬菜类','http://localhost:8080/api/5e88ccad-e4bf-4082-ab1c-34a460681486.jpg','山东','斤',0,NULL,222,'0',0,NULL,'2025-12-02 15:31:35','2025-12-16 08:32:55',0),(15,'樱桃','11','蔷薇科水果，果实小巧圆润、色泽鲜红，果肉细腻多汁、酸甜适口，富含维生素 C、花青素及铁元素。成熟期集中在夏季，可鲜食或制作果酱、果酒，是兼具观赏与食用价值的高端水果品种。','水果类','http://localhost:8080/api/2a4164d3-5771-494d-b8ee-79725850fbfa.jpg','11','11',0,NULL,11,'0',0,NULL,'2025-12-02 15:39:40','2025-12-16 08:32:55',0),(16,'核桃','22','胡桃科坚果，果实呈椭圆形、外壳坚硬，果仁富含不饱和脂肪酸、蛋白质及钙、磷等营养成分。可鲜食、炒熟后食用，也可用于烘焙、榨油，具有补脑益智、润肠通便的传统功效，是常见的坚果类健康食品。','水果类','http://localhost:8080/api/ef4b439b-88f2-4e5e-997e-9991a0591deb.jpg','22','22',0,NULL,22,'0',0,NULL,'2025-12-02 15:40:27','2025-12-08 16:26:10',0),(17,'葡萄','33','：葡萄科藤本植物果实，品种繁多（如巨峰、阳光玫瑰），色泽从紫黑、红到翠绿不等，果肉多汁、酸甜适中，富含葡萄糖、维生素 C 及抗氧化物质。可鲜食、酿造葡萄酒或制作葡萄干、葡萄汁，是全球广泛种植的经济型水果。','水果类','http://localhost:8080/api/425ac02c-60f5-4a63-93a7-b2aeef183896.jpg','33','33',0,NULL,33,'0',68,NULL,'2025-12-02 15:43:05','2025-12-08 16:26:10',0),(18,'猪皮','11','生猪的表皮组织，富含胶原蛋白、弹性蛋白及脂肪，质地柔韧。经处理后可制作皮冻、红烧猪皮、皮革制品等，其中食用类猪皮具有滋阴润燥、养颜护肤的食疗价值，是兼具食用与工业用途的农产品加工原料。','肉类','http://localhost:8080/api/0245011f-0117-48e0-b135-bfb759dfeb07.jpg','11','11',0,NULL,11,'0',68,NULL,'2025-12-02 15:49:44','2025-12-16 08:32:55',0),(19,'葡萄','12','葡萄科藤本植物果实，品种繁多（如巨峰、阳光玫瑰），色泽从紫黑、红到翠绿不等，果肉多汁、酸甜适中，富含葡萄糖、维生素 C 及抗氧化物质。可鲜食、酿造葡萄酒或制作葡萄干、葡萄汁，是全球广泛种植的经济型水果。','水果类','http://localhost:8080/api/5ca31b69-aa94-4286-bc50-99d7a419c50b.jpg','sss','斤',0,NULL,233,'0',68,NULL,'2025-12-02 19:05:18','2025-12-08 16:26:10',0),(20,'薏仁','22','又名 “薏苡仁”，既是粮食作物也是药用食材，富含薏苡仁酯、膳食纤维及多种氨基酸。颗粒饱满、质地坚实，可煮粥、煲汤或磨粉冲服，具有利水渗湿、健脾止泻的传统功效，是药食同源的代表性作物。','豆类','http://localhost:8080/api/64232a2d-11f8-4ce1-bb37-f39a70494187.jpg','55','33',0,NULL,66,'0',70,NULL,'2025-12-02 19:17:47','2025-12-08 16:26:10',0),(21,'红豆','11','名 “赤小豆”，属于豆科杂粮，籽粒呈红色、质地坚硬，富含蛋白质、膳食纤维及钾、镁等矿物质。可煮粥、煲汤、制作豆沙馅，也常用于杂粮搭配食用，兼具清热利湿、补血养颜的食疗作用，是日常饮食中常见的杂粮品种。','豆类','http://localhost:8080/api/48b6fc8a-6650-4cfc-8c82-50f0aa10f58f.jpg','11','11',0,'<p>11😀</p>',11,'0',68,NULL,'2025-12-02 19:48:09','2025-12-16 08:32:55',0),(22,'蚕豆','2.99','又称 “胡豆”，豆科作物，籽粒饱满、口感绵密，富含蛋白质、膳食纤维及维生素 C、钙等营养成分。可鲜食（清炒、凉拌）、干制后煲汤或加工成豆制品，是我国南方地区广泛种植的杂粮作物，兼具食用与饲料价值。','豆类','http://localhost:8080/api/b1b90232-f278-46da-bf94-7baf0c790f1a.jpg','11','斤',0,NULL,10973,'0',71,NULL,'2025-12-02 20:15:06','2025-12-16 08:32:55',0),(23,'红枣','11','鼠李科枣属植物果实，又名 “大枣”，果实鲜红、果肉肥厚，富含糖分、维生素 C 及多种矿物质。可鲜食、干制后煲汤、煮粥或泡水饮用，具有补中益气、养血安神的传统功效，是药食同源的经典食材，也是我国特色农产品之一。','水果类','http://localhost:8080/api/00086ba6-a3d9-4452-b58c-b97828b04854.jpg','11','11',0,NULL,11,'0',68,NULL,'2025-12-03 15:47:31','2025-12-08 16:26:10',0),(24,'苹果','11','蔷薇科水果，全球产量最高的水果之一，果实圆润、色泽丰富（红、黄、绿），果肉脆嫩、酸甜多汁，富含果胶、维生素 C 及抗氧化物质。可鲜食或制作苹果酱、苹果派，具有生津止渴、健脾益胃的功效，是日常饮食中最常见的水果之一。','水果类','http://localhost:8080/api/f9882509-bd09-413e-8846-8c6e769ae5e8.jpg','山东','斤',0,'<p>苹果是一种常见而受欢迎的水果，外形圆润，果皮光滑，颜色从青绿到鲜红不等。它果肉脆嫩，汁水丰富，味道清甜微酸，既可直接食用，也适合榨汁、烘焙或制成干果。苹果富含维生素C、膳食纤维和抗氧化物质，有助于增强免疫力、促进消化，是健康饮食的理想选择。</p>',2345,'0',72,NULL,'2025-12-04 09:08:44','2025-12-08 16:26:10',0),(25,'西瓜','1.2','葫芦科蔓生植物果实，夏季标志性水果，果实硕大、外皮绿白相间，果肉鲜红（或黄瓤）、汁多味甜，富含水分、葡萄糖及维生素 C。具有清热解暑、补充水分的功效，可鲜食或制作西瓜汁，是夏季消暑解渴的首选水果。','水果类','http://localhost:8080/api/202ad897-a4de-40a7-8e3f-c9222b1bd129.jpg','11','jin',0,NULL,1244,'0',72,NULL,'2025-12-04 10:25:46','2025-12-16 08:32:55',0),(26,'草鱼','11','鲤形目鲤科鱼类，我国淡水养殖的 “四大家鱼” 之一，体型修长、肉质鲜嫩，富含优质蛋白、不饱和脂肪酸及钙、磷等营养成分。适应性强、生长迅速，可清蒸、红烧、水煮等多种方式烹饪，是我国居民日常食用的主要淡水鱼品种，产量居淡水鱼前列。','肉类','http://localhost:8080/api/6aeb52bc-e6bc-4297-bf8c-aed9db6d62f9.jpg','55','33',0,NULL,5553,'0',68,NULL,'2025-12-05 11:21:28','2025-12-20 14:06:40',0),(27,'板栗','23',NULL,'水果类','http://localhost:8080/api/d39ee7b5-c493-4f48-b2f4-b0a0079cb9f6.jpg',NULL,'1',0,NULL,0,'0',68,NULL,'2025-12-14 16:03:23','2025-12-14 20:58:02',0);
/*!40000 ALTER TABLE `r_products` ENABLE KEYS */;

--
-- Table structure for table `sys_user`
--

DROP TABLE IF EXISTS `sys_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sys_user` (
  `user_id` int NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '账号',
  `password` varchar(200) NOT NULL COMMENT '密码',
  `nickname` varchar(200) NOT NULL COMMENT '昵称',
  `avatar` varchar(200) DEFAULT NULL COMMENT '头像',
  `sex` int DEFAULT NULL COMMENT '性别',
  `phone` varchar(200) DEFAULT NULL COMMENT '手机号',
  `email` varchar(200) DEFAULT NULL COMMENT '邮箱',
  `status` int NOT NULL DEFAULT '0' COMMENT '状态, 0正常, 1...',
  `deleted` int NOT NULL DEFAULT '0' COMMENT '是否删除, 0否,...',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `type` varchar(255) DEFAULT NULL COMMENT '用户类型',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_nickname` (`nickname`),
  KEY `idx_phone` (`phone`),
  KEY `idx_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=99 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sys_user`
--

/*!40000 ALTER TABLE `sys_user` DISABLE KEYS */;
INSERT INTO `sys_user` (`user_id`, `username`, `password`, `nickname`, `avatar`, `sex`, `phone`, `email`, `status`, `deleted`, `create_time`, `update_time`, `type`) VALUES (1,'admin','123456','系统管理员','http://localhost:8080/api/0891cbf7-f493-4f8a-81e5-7b21f13a7d06.jpg',0,'13800138000','admin@example.com',0,0,'2025-11-15 06:12:56','2025-11-15 06:12:56','管理员'),(30,'巴黎','123456789','周6','http://localhost:8080/api/6d8a18aa-a3bd-4fa1-a453-9a480a145a2e.jpg',1,'13800138000','admin@example.com',0,0,'2025-11-15 06:12:56','2025-11-15 06:12:56','助农'),(42,'huhu','123456','baba',NULL,1,'15877456874','2244@qq.com',0,0,'2025-11-24 02:03:21','2025-11-24 02:03:21','普通用户'),(44,'155','147852','nan',NULL,0,'12345','12345',0,0,'2025-11-24 02:43:59','2025-11-24 02:43:59','管理员'),(46,'4550','13gvcxz','asdf',NULL,0,NULL,NULL,0,0,'2025-11-24 02:45:01','2025-12-16 00:59:41','普通用户'),(48,'zxc','zxcvbzx','sdfg',NULL,0,'zx',NULL,0,0,'2025-11-24 02:45:44','2025-12-16 00:59:41','普通用户'),(50,'xc','asdfghjk','xcvb',NULL,1,'xcvbn52','6324',0,0,'2025-11-24 02:46:30','2025-11-24 02:46:30','管理员'),(52,'asd','1455887','asd',NULL,0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(53,'45','555211','电饭锅',NULL,0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','助农'),(54,'001','e10adc3949ba59abbe56e057f20f883e','周5','https://example.com/avatar/admin.jpg',1,'13800138000','admin@example.com',0,0,'2025-11-15 06:12:56','2025-11-15 06:12:56','助农'),(55,'002','1254','nina','',1,'1234','sdf',0,0,'2025-11-24 02:41:03','2025-11-24 02:41:03','助农'),(56,'003','1455887','asd','',0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(57,'004','555211','电饭锅','',0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','普通用户'),(59,'445','e10adc3949ba59abbe56e057f20f883e','系统管理员','https://example.com/avatar/admin.jpg',1,'13800138000','admin@example.com',0,0,'2025-11-26 10:24:16','2025-11-26 10:24:16','管理员'),(63,'007','e10adc3949ba59abbe56e057f20f883e','周5','https://example.com/avatar/admin.jpg',1,'13800138000','admin@example.com',0,0,'2025-11-15 06:12:56','2025-11-15 06:12:56','助农'),(64,'0dv','1254','nina','',1,'1234','sdf',0,0,'2025-11-24 02:41:03','2025-11-24 02:41:03','助农'),(65,'00fd','1455887','asd','',0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(66,'00xc4','555211','电饭锅','',0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','助农'),(67,'丽丽','123456','丽丽',NULL,NULL,'15877774444',NULL,1,0,'2025-11-27 09:41:12','2025-12-16 00:59:41','普通用户'),(68,'test01','e10adc3949ba59abbe56e057f20f883e','nini',NULL,NULL,'1222222222',NULL,1,0,'2025-11-29 03:39:41','2025-12-16 00:59:41','普通用户'),(69,'用户_1764390491339','125456','普通用户',NULL,NULL,NULL,NULL,1,0,'2025-11-29 04:28:11','2025-12-16 00:59:41','普通用户'),(70,'lili','e10adc3949ba59abbe56e057f20f883e','lili',NULL,NULL,'12345678900',NULL,1,0,'2025-12-02 11:11:22','2025-12-16 00:59:41','管理员'),(71,'nana','e10adc3949ba59abbe56e057f20f883e','nana',NULL,NULL,'11111111111',NULL,1,0,'2025-12-02 12:14:28','2025-12-02 12:14:28','普通用户'),(72,'shuigui','e10adc3949ba59abbe56e057f20f883e','shuigui',NULL,NULL,'11111111111',NULL,1,0,'2025-12-04 01:05:07','2025-12-04 01:05:07','普通用户'),(73,'滴滴滴','14e1b600b1fd579f47433b88e8d85291','滴滴滴','',1,'12345678900','',1,0,'2025-12-02 11:11:22','2025-12-02 11:11:22','普通用户'),(74,'对对对','14e1b600b1fd579f47433b88e8d85291','对对对','',0,'11111111111','',1,0,'2025-12-02 12:14:28','2025-12-02 12:14:28','普通用户'),(75,'叭叭叭','14e1b600b1fd579f47433b88e8d85291','叭叭叭','',1,'11111111111','',1,0,'2025-12-04 01:05:07','2025-12-04 01:05:07','普通用户'),(78,'AAA','83b4ef5ae4bb360c96628aecda974200','nan','',0,'12345','12345',0,0,'2025-11-24 02:43:59','2025-11-24 02:43:59','管理员'),(79,'BBB','0f182b6f4d236d498dd27947d91bdae0','asdf','',0,'','',0,0,'2025-11-24 02:45:01','2025-11-24 02:45:01','普通用户'),(80,'CCC','e59f113e8d48c6e9a28b494f909cc544','sdfg','',0,'zx','',0,0,'2025-11-24 02:45:44','2025-11-24 02:45:44','普通用户'),(81,'DDD','bf709005906087dc1256bb4449d8774d','xcvb','',1,'xcvbn52','6324',0,0,'2025-11-24 02:46:30','2025-11-24 02:46:30','管理员'),(82,'EEE','5fd8a7888339f18444d5f9f6eb62380e','asd','',0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(83,'FFF','0ebaa9bace8fedd9c20666d52f5d3414','电饭锅','',0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','助农'),(84,'AAA建材','e10adc3949ba59abbe56e057f20f883e','啦啦啦','http://localhost:8080/api/36d0ff17-aaaf-43df-b004-9b2b5601d701.jpg',0,'11111112538','aaa',1,0,'2025-12-14 11:28:50','2025-12-14 11:28:50','普通用户'),(85,'baba','e10adc3949ba59abbe56e057f20f883e','baba',NULL,NULL,'1111',NULL,1,0,'2025-12-16 01:00:09','2025-12-16 01:00:09','普通用户'),(86,'BBB1','40c76732fc9d2ba265da09286a856faf','asdf','',0,'','',0,0,'2025-11-24 02:45:01','2025-11-24 02:45:01','普通用户'),(87,'CCC2','8951b18361e3b8d1f4d03a423b353e9d','sdfg','',0,'zx','',0,0,'2025-11-24 02:45:44','2025-11-24 02:45:44','普通用户'),(88,'DDD3','97d256a4a745b44bc27ce1146653a17c','xcvb','',1,'xcvbn52','6324',0,0,'2025-11-24 02:46:30','2025-11-24 02:46:30','管理员'),(89,'EEE4','75b15161b38d91f292b423cb12e266c4','asd','',0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(90,'FFF5','823f82e379f1c9e013397b324ed507d1','电饭锅','',0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','助农'),(91,'BBB2','40c76732fc9d2ba265da09286a856faf','asdf','',0,'','',0,0,'2025-11-24 02:45:01','2025-11-24 02:45:01','普通用户'),(92,'CCC3','8951b18361e3b8d1f4d03a423b353e9d','sdfg','',0,'zx','',0,0,'2025-11-24 02:45:44','2025-11-24 02:45:44','普通用户'),(93,'DDD4','97d256a4a745b44bc27ce1146653a17c','xcvb','',1,'xcvbn52','6324',0,0,'2025-11-24 02:46:30','2025-11-24 02:46:30','管理员'),(94,'EEE5','75b15161b38d91f292b423cb12e266c4','asd','',0,'z852','10',0,0,'2025-11-24 02:52:51','2025-11-24 02:52:51','助农'),(95,'FFF4','823f82e379f1c9e013397b324ed507d1','电饭锅','',0,'5241','sdfgh',0,0,'2025-11-24 03:08:01','2025-11-24 03:08:01','助农'),(96,'111','e10adc3949ba59abbe56e057f20f883e','lili',NULL,NULL,'1111111',NULL,1,0,'2025-12-20 07:06:45','2025-12-20 07:06:45','普通用户'),(98,'HAHS','202cb962ac59075b964b07152d234b70','111',NULL,NULL,'1111',NULL,1,0,'2025-12-20 07:10:14','2025-12-20 07:10:14','普通用户');
/*!40000 ALTER TABLE `sys_user` ENABLE KEYS */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-24 15:10:35
