-- MySQL dump 10.13  Distrib 8.0.23, for Linux (x86_64)
--
-- Host: 127.0.0.1    Database: petmavet
-- ------------------------------------------------------
-- Server version	8.0.23-0ubuntu0.20.04.1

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
-- Table structure for table `laboratories`
--

DROP TABLE IF EXISTS `laboratories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `laboratories` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_laboratory_user_id_created_idx` (`user_id_created`),
  KEY `fk_laboratory_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_laboratory_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_laboratory_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `laboratories`
--

LOCK TABLES `laboratories` WRITE;
/*!40000 ALTER TABLE `laboratories` DISABLE KEYS */;
INSERT INTO `laboratories` VALUES (6,'Roche',10,10,'2021-03-13 20:38:26','2021-03-13 20:38:26');
/*!40000 ALTER TABLE `laboratories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lots`
--

DROP TABLE IF EXISTS `lots`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lots` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `medicine_id` int unsigned NOT NULL,
  `provider_id` int unsigned NOT NULL,
  `unit_purchase_price` decimal(10,0) unsigned NOT NULL,
  `unit_selling_price` decimal(10,0) unsigned NOT NULL,
  `total_amount` int unsigned NOT NULL,
  `remaining_amount` int unsigned NOT NULL,
  `unit_quantity` int unsigned NOT NULL,
  `used_unit_quantity` int DEFAULT NULL,
  `manufacturing_date` date DEFAULT NULL,
  `expiration_date` date NOT NULL,
  `barcode` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_lots_medicine_id_idx` (`medicine_id`),
  KEY `fk_lots_provider_id_idx` (`provider_id`),
  KEY `fk_lots_user_id_created_idx` (`user_id_created`),
  KEY `fk_lots_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_lots_medicine_id` FOREIGN KEY (`medicine_id`) REFERENCES `medicines` (`id`),
  CONSTRAINT `fk_lots_provider_id` FOREIGN KEY (`provider_id`) REFERENCES `providers` (`id`),
  CONSTRAINT `fk_lots_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_lots_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lots`
--

LOCK TABLES `lots` WRITE;
/*!40000 ALTER TABLE `lots` DISABLE KEYS */;
/*!40000 ALTER TABLE `lots` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `medicines`
--

DROP TABLE IF EXISTS `medicines`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `medicines` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `active_principle` varchar(45) DEFAULT NULL,
  `pharmacological_group_id` int unsigned NOT NULL,
  `pharmacological_class_id` int unsigned NOT NULL,
  `presentation_id` int unsigned NOT NULL,
  `laboratory_id` int unsigned NOT NULL,
  `generic` tinyint unsigned NOT NULL,
  `requires_prescrition` tinyint unsigned NOT NULL,
  `unity_quantity` decimal(10,0) unsigned NOT NULL,
  `unity_id` int unsigned NOT NULL,
  `description` text,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_medicines_pharmacological_group_id_idx` (`pharmacological_group_id`),
  KEY `fk_medicines_pharmacological_class_id_idx` (`pharmacological_class_id`),
  KEY `fk_medicines_presentation_id_idx` (`presentation_id`),
  KEY `fk_medicines_laboratory_id_idx` (`laboratory_id`),
  KEY `fk_medicines_unity_id_idx` (`unity_id`),
  KEY `fk_medicines_user_id_created_idx` (`user_id_created`),
  KEY `fk_medicines_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_medicines_laboratory_id` FOREIGN KEY (`laboratory_id`) REFERENCES `laboratories` (`id`),
  CONSTRAINT `fk_medicines_pharmacological_class_id` FOREIGN KEY (`pharmacological_class_id`) REFERENCES `pharmacological_classes` (`id`),
  CONSTRAINT `fk_medicines_pharmacological_group_id` FOREIGN KEY (`pharmacological_group_id`) REFERENCES `pharmacological_groups` (`id`),
  CONSTRAINT `fk_medicines_presentation_id` FOREIGN KEY (`presentation_id`) REFERENCES `presentations` (`id`),
  CONSTRAINT `fk_medicines_unity_id` FOREIGN KEY (`unity_id`) REFERENCES `unities` (`id`),
  CONSTRAINT `fk_medicines_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_medicines_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `medicines`
--

LOCK TABLES `medicines` WRITE;
/*!40000 ALTER TABLE `medicines` DISABLE KEYS */;
/*!40000 ALTER TABLE `medicines` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `permitions`
--

DROP TABLE IF EXISTS `permitions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permitions` (
  `id` int unsigned NOT NULL,
  `type` varchar(45) NOT NULL,
  `description` varchar(45) NOT NULL,
  `created_at` datetime DEFAULT NULL,
  `updated_at` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_permition_UNIQUE` (`id`),
  UNIQUE KEY `type_UNIQUE` (`type`),
  UNIQUE KEY `description_UNIQUE` (`description`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `permitions`
--

LOCK TABLES `permitions` WRITE;
/*!40000 ALTER TABLE `permitions` DISABLE KEYS */;
INSERT INTO `permitions` VALUES (1,'ADMINISTRATOR','Administrador','2021-02-26 19:50:35','2021-02-26 19:50:35'),(2,'VETERINARY','Médico Veterinário','2021-03-06 22:07:09','2021-03-06 22:07:09');
/*!40000 ALTER TABLE `permitions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pharmacological_classes`
--

DROP TABLE IF EXISTS `pharmacological_classes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pharmacological_classes` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_pharmacological_class_user_id_created_idx` (`user_id_created`),
  KEY `fk_pharmacological_class_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_pharmacological_class_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_pharmacological_class_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pharmacological_classes`
--

LOCK TABLES `pharmacological_classes` WRITE;
/*!40000 ALTER TABLE `pharmacological_classes` DISABLE KEYS */;
INSERT INTO `pharmacological_classes` VALUES (1,'teste',10,10,'2021-03-30 20:11:58','2021-03-30 20:11:58');
/*!40000 ALTER TABLE `pharmacological_classes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pharmacological_groups`
--

DROP TABLE IF EXISTS `pharmacological_groups`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pharmacological_groups` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_pharmacological_group_user_id_created_idx` (`user_id_created`),
  KEY `fk_pharmacological_group_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_pharmacological_group_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_pharmacological_group_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pharmacological_groups`
--

LOCK TABLES `pharmacological_groups` WRITE;
/*!40000 ALTER TABLE `pharmacological_groups` DISABLE KEYS */;
INSERT INTO `pharmacological_groups` VALUES (1,'Antibótico',10,10,'2021-03-12 22:12:32','2021-03-12 22:12:32'),(2,'Antinflamatório',10,10,'2021-03-12 22:12:58','2021-03-12 22:13:33');
/*!40000 ALTER TABLE `pharmacological_groups` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `presentations`
--

DROP TABLE IF EXISTS `presentations`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `presentations` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_presentation_user_id_created_idx` (`user_id_created`),
  KEY `fk_presentation_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_presentation_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_presentation_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `presentations`
--

LOCK TABLES `presentations` WRITE;
/*!40000 ALTER TABLE `presentations` DISABLE KEYS */;
INSERT INTO `presentations` VALUES (4,'Injetável',10,10,'2021-03-13 20:14:53','2021-03-13 20:14:53'),(5,'Cápsulas',10,10,'2021-03-13 20:15:09','2021-03-13 20:15:09');
/*!40000 ALTER TABLE `presentations` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `providers`
--

DROP TABLE IF EXISTS `providers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `providers` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `phone` varchar(45) DEFAULT NULL,
  `contact_name` varchar(45) DEFAULT NULL,
  `contact_phone` varchar(45) DEFAULT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_providers_user_id_created_idx` (`user_id_created`),
  KEY `fk_providers_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_providers_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_providers_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `providers`
--

LOCK TABLES `providers` WRITE;
/*!40000 ALTER TABLE `providers` DISABLE KEYS */;
INSERT INTO `providers` VALUES (2,'Roche','87','Ariosvaldo','81','2021-03-31 19:32:13','2021-03-31 19:32:13',10,10);
/*!40000 ALTER TABLE `providers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `unities`
--

DROP TABLE IF EXISTS `unities`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `unities` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `initials` varchar(15) NOT NULL,
  `description` varchar(45) NOT NULL,
  `user_id_created` int unsigned NOT NULL,
  `user_id_updated` int unsigned NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  KEY `fk_unity_user_id_created_idx` (`user_id_created`),
  KEY `fk_unity_user_id_updated_idx` (`user_id_updated`),
  CONSTRAINT `fk_unity_user_id_created` FOREIGN KEY (`user_id_created`) REFERENCES `users` (`id`),
  CONSTRAINT `fk_unity_user_id_updated` FOREIGN KEY (`user_id_updated`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `unities`
--

LOCK TABLES `unities` WRITE;
/*!40000 ALTER TABLE `unities` DISABLE KEYS */;
INSERT INTO `unities` VALUES (1,'mg','miligrama',10,10,'2021-03-30 20:15:41','2021-03-30 20:15:41');
/*!40000 ALTER TABLE `unities` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` int unsigned NOT NULL AUTO_INCREMENT,
  `ref_id_permition` int unsigned NOT NULL,
  `name` varchar(64) DEFAULT NULL,
  `cpf` varchar(64) DEFAULT NULL,
  `office` varchar(64) DEFAULT NULL,
  `login` varchar(45) NOT NULL,
  `salt` varchar(64) NOT NULL,
  `password` varchar(64) NOT NULL,
  `active` tinyint NOT NULL,
  `created_at` datetime NOT NULL,
  `updated_at` datetime NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`),
  UNIQUE KEY `login_UNIQUE` (`login`),
  UNIQUE KEY `name_UNIQUE` (`name`),
  UNIQUE KEY `cpf_UNIQUE` (`cpf`),
  KEY `fk_user_permition_idx` (`ref_id_permition`),
  CONSTRAINT `fk_user_permition` FOREIGN KEY (`ref_id_permition`) REFERENCES `permitions` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (10,1,'admin','00000000000','admin','admin','199160407','d2fe2f61cde836f03c7a3f1f82d316649d14c1a3ec87b98ae80cd1d7f954fc7d',1,'2021-03-06 15:08:31','2021-03-06 21:35:54'),(16,2,'Maria','00000000001','Médica Veterinária','maria','642971716','0f738429f72db208104f4b60ffadd03cecb3e12f6043fe8e2036762faf07f029',1,'2021-03-06 22:05:23','2021-03-06 22:55:13');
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

-- Dump completed on 2021-04-20 15:35:45
