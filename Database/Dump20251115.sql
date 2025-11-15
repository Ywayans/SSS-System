-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: sss_system
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `contributions`
--

DROP TABLE IF EXISTS `contributions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contributions` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `sss_number` varchar(50) NOT NULL,
  `membership_type` varchar(100) NOT NULL,
  `contribution_period` varchar(100) NOT NULL,
  `income` decimal(12,2) NOT NULL,
  `contribution_amount` decimal(12,2) NOT NULL,
  `amount_paid` decimal(12,2) NOT NULL,
  `payment_status` varchar(50) NOT NULL,
  `payment_method` varchar(50) NOT NULL,
  `bank_name` varchar(100) DEFAULT NULL,
  `account_number` varchar(100) DEFAULT NULL,
  `account_holder_name` varchar(100) DEFAULT NULL,
  `receipt_number` varchar(100) DEFAULT NULL,
  `remarks` varchar(255) DEFAULT NULL,
  `payment_date` date NOT NULL DEFAULT (curdate()),
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  CONSTRAINT `contributions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `contributions`
--

LOCK TABLES `contributions` WRITE;
/*!40000 ALTER TABLE `contributions` DISABLE KEYS */;
INSERT INTO `contributions` VALUES (1,4,'79-3963120-8','Employed','January 2020 - February 2020',50000.00,7500.00,7500.00,'Paid','Bank Transfer','Sea Bank','12345','Jp Ywayan','284030911397','2025-11-04','2025-11-04','2025-11-04 06:20:19'),(2,4,'79-3963120-8','Employed','January 2020 - February 2020',50000.00,7500.00,7000.00,'Pending','E-Wallet','Maya E-Wallet','12345','Jp Ywayan','693423148728','2025-11-04','2025-11-04','2025-11-04 08:30:53'),(3,4,'79-3963120-8','Employed','January 2020 - February 2020',50000.00,7500.00,7000.00,'Pending','Bank Transfer','ewq','123','wqe','355673861081','2025-11-04','2025-11-04','2025-11-04 08:36:16'),(4,4,'683399237664','Employed','January 2020 - February 2020',10000.00,1500.00,1500.00,'Paid','E-Wallet','Maya','12345','Jp','525882291630','2025-11-04','2025-11-04','2025-11-04 08:46:24'),(5,4,'79-3963120-8','Employed','January 2020 - February 2020',50000.00,7500.00,7000.00,'Pending','E-Wallet','Maya','12345','Jp Ywayan','310805878941','2025-11-04','2025-11-04','2025-11-04 08:50:46'),(6,6,'918479145522','Employed','January 2020 - February 2020',50000.00,7500.00,7500.00,'Paid','Bank Transfer','Sea Bank','12345','Jp Ywayan','922138898640','2025-11-04','2025-11-04','2025-11-04 09:01:11'),(7,4,'683399237664','Voluntary','March 2020 - May 2020',150000.00,22500.00,22500.00,'Paid','Bank Transfer','BPI Bank','54321','Jp Ywayan','687408518053','2025-11-07','2025-11-07','2025-11-07 09:57:15'),(8,4,'683399237664','Employed','January 2021 - February 2021',100000321.00,15000048.15,5.00,'Pending','Bank Transfer','BPO','0','Jp','115615569214','Auto Payment','2025-11-10','2025-11-09 16:09:35'),(9,7,'647862130747','Employed','January 2025 - February 2025',25000.00,3750.00,3750.00,'Paid','E-Wallet','Maya','0231','Jp Ywayan','815078746405','Auto Payment','2025-11-14','2025-11-14 08:10:14'),(10,7,'647862130747','Employed','January 2025 - March 2025',50000.00,7500.00,7500.00,'Paid','Bank Transfer','Sea Bank','321','Jp Ywayan','168341850092','Auto Payment','2025-11-14','2025-11-14 08:33:28'),(11,7,'647862130747','Employed','March 2025 - April 2025',70000.00,10500.00,500.00,'Pending','Bank Transfer','Sea Bank','123','Jp Ywayan','671189295660','Auto Payment','2025-11-14','2025-11-14 08:40:31'),(12,7,'647862130747','Self-Employed','February 2025 - March 2025',40000.00,6000.00,2500.00,'Pending','Bank Transfer','Sea Bank','123','Jp Ywayan','716362634124','Auto Payment','2025-11-14','2025-11-14 08:41:41'),(13,3,'917542868731','Self-Employed','February 2025 - March 2025',60000.00,9000.00,9000.00,'Paid','Bank Transfer','Sea Bank','Donal Trump','Jp Ywayan','208280824785','Auto Payment','2025-11-14','2025-11-14 09:00:39');
/*!40000 ALTER TABLE `contributions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int NOT NULL AUTO_INCREMENT,
  `crn` varchar(20) NOT NULL,
  `first_name` varchar(50) NOT NULL,
  `middle_name` varchar(50) DEFAULT NULL,
  `last_name` varchar(50) NOT NULL,
  `address` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `contact_number` varchar(20) NOT NULL,
  `date_of_birth` date NOT NULL,
  `civil_status` varchar(20) DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `image_path` varchar(255) DEFAULT NULL,
  `sss_id` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `crn` (`crn`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'408876722885','John Patrick','Geslani','Ywayan','Sanja Mayor Tanza, Cavite',NULL,'+63 9705726165','2005-08-14','Single','Male','12345','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','69-2131518-5'),(2,'478046698744','John Patrick','Geslani','Ywayan','Tanza, Cavite','jpywayan08@gmail.com','+63 9705726165','2005-08-14','Single','Male','12345','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','53-7111662-9'),(3,'917542868731','Donald','USA','Trump','Washington, USA','donaldtrump123@gmail.com','+63 9705726165','2005-03-01','Single','Male','123','C:\\Users\\Administrator\\Documents\\Profiles\\images (1).jpg','45-4217934-7'),(4,'683399237664','John Patrick','Geslani','Ywayan','Tanza, Cavite','jpywayan08@gmail.com','+63 9705726165','2005-08-14','Single','Male','54321','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','79-3963120-8'),(5,'404790539129','John Patrick','Geslani','Ywayan','Tanza, Cavite','jpywayan08@gmail.com','+63 9705726165','2005-08-14','Single','Male','12345','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','86-7004796-1'),(6,'918479145522','John Patrick','Geslani','Ywayan','Tanza, Cavite','jpywayan08@gmail.com','+63 9705726165','2005-08-14','Single','Male','12345','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','98-5924316-7'),(7,'647862130747','John Patrick','Geslani','Ywayan','Tanza, Cavite','jpywayan08@gmail.com','+63 9705726165','2005-08-14','Single','Male','123','C:\\Users\\Administrator\\Documents\\Profiles\\6115938927794832163 (3) (1).jpg','73-9517211-0');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-15 15:00:16
