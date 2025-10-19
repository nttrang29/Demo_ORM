-- MySQL dump for salon_demo products

DROP TABLE IF EXISTS `products`;
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `category` varchar(100) DEFAULT NULL,
  `price` double DEFAULT NULL,
  `in_stock` bit(1) DEFAULT b'1',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `products` (`id`, `name`, `category`, `price`, `in_stock`) VALUES
  (1,'Dầu gội phục hồi','Shampoo',12.50,b'1'),
  (2,'Kem ủ tóc','Treatment',18.00,b'1'),
  (3,'Tinh dầu dưỡng','Serum',25.00,b'1'),
  (4,'Sáp vuốt tóc','Styling',9.90,b'1'),
  (5,'Máy sấy tóc mini','Device',35.00,b'0'),
  (6,'Thuốc uốn tóc','Chemical',40.00,b'0'),
  (7,'Nước rửa tay khô','Hygiene',5.50,b'1'),
  (8,'Mũ trùm tóc','Accessory',2.00,b'1'),
  (9,'Máy kẹp tóc','Device',49.00,b'0');


