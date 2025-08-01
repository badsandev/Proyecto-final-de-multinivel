-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: latiendademitia
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `datos_domiciliario`
--

DROP TABLE IF EXISTS `datos_domiciliario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `datos_domiciliario` (
  `numeroid` int NOT NULL,
  `placa` varchar(20) DEFAULT NULL,
  `tipo_vehiculo` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`numeroid`),
  CONSTRAINT `datos_domiciliario_ibfk_1` FOREIGN KEY (`numeroid`) REFERENCES `persona` (`numeroid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `datos_domiciliario`
--

LOCK TABLES `datos_domiciliario` WRITE;
/*!40000 ALTER TABLE `datos_domiciliario` DISABLE KEYS */;
INSERT INTO `datos_domiciliario` VALUES (1067890123,'ABC123','Moto'),(1078901234,'DEF456','Bicicleta'),(1089012345,'JKL012','Moto'),(1090123456,'GHI789','Carro');
/*!40000 ALTER TABLE `datos_domiciliario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_factura`
--

DROP TABLE IF EXISTS `detalle_factura`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_factura` (
  `id_factura` varchar(20) NOT NULL,
  `id_menu` int NOT NULL,
  `cantidad` int NOT NULL,
  `precio_unitario` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_factura`,`id_menu`),
  KEY `id_menu` (`id_menu`),
  CONSTRAINT `detalle_factura_ibfk_1` FOREIGN KEY (`id_factura`) REFERENCES `factura` (`id_factura`),
  CONSTRAINT `detalle_factura_ibfk_2` FOREIGN KEY (`id_menu`) REFERENCES `menu` (`id_menu`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_factura`
--

LOCK TABLES `detalle_factura` WRITE;
/*!40000 ALTER TABLE `detalle_factura` DISABLE KEYS */;
INSERT INTO `detalle_factura` VALUES ('080720250001',1,2,8000.00),('080720250001',3,1,12000.00),('080720250002',2,3,7000.00),('202507080001010',1,1,18000.00),('202507080002719',1,1,18000.00),('202507080003474',11,1,11000.00),('202507080003474',21,1,7000.00),('202507080004492',18,1,9000.00),('202507080004492',21,2,7000.00),('202507080005034',2,1,16000.00),('202507080008112',2,1,16000.00),('202507080008112',11,2,11000.00),('202507080008112',21,2,7000.00),('202507080008970',1,1,18000.00),('202507080009941',3,1,17000.00),('202507081056846',1,1,18000.00),('202507081149896',13,1,10000.00),('202507081149896',25,1,6000.00),('202507090005943',1,1,18000.00),('202507090009754',3,1,17000.00),('202507090009908',1,1,18000.00),('202507090009908',7,1,14000.00),('202507091022756',11,1,11000.00),('202507091137552',1,1,18000.00);
/*!40000 ALTER TABLE `detalle_factura` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `factura`
--

DROP TABLE IF EXISTS `factura`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `factura` (
  `id_factura` varchar(20) NOT NULL,
  `id_cliente` int NOT NULL,
  `hora` time NOT NULL,
  `fecha` date NOT NULL,
  `metodo_pago` varchar(20) DEFAULT NULL,
  `estado` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id_factura`),
  KEY `id_cliente` (`id_cliente`),
  CONSTRAINT `factura_ibfk_1` FOREIGN KEY (`id_cliente`) REFERENCES `persona` (`numeroid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `factura`
--

LOCK TABLES `factura` WRITE;
/*!40000 ALTER TABLE `factura` DISABLE KEYS */;
INSERT INTO `factura` VALUES ('080720250001',1034567890,'08:00:00','2025-07-08','efectivo','aceptado'),('080720250002',1023456789,'08:10:00','2025-07-08','nequi','rechazado'),('202507080001010',1034567890,'07:57:06','2025-07-08','efectivo','aceptado'),('202507080002719',1034567890,'10:49:59','2025-07-08','efectivo','aceptado'),('202507080003474',1134567890,'06:32:03','2025-07-08','efectivo','aceptado'),('202507080004492',1134567890,'06:11:31','2025-07-08','efectivo','rechazado'),('202507080005034',1034567890,'05:55:01','2025-07-08','efectivo','rechazado'),('202507080008112',1134567890,'07:32:22','2025-07-08','efectivo','en_camino'),('202507080008970',1134567890,'07:30:31','2025-07-08','efectivo','aceptado'),('202507080009941',1134567890,'07:20:21','2025-07-08','efectivo','aceptado'),('202507081056846',1056789012,'09:21:18','2025-07-08','Nequi','pendiente'),('202507081149896',1145678901,'09:26:10','2025-07-08','Efectivo','pendiente'),('202507090005943',1134567890,'12:13:12','2025-07-09','efectivo','pendiente'),('202507090009754',1112345678,'08:16:49','2025-07-09','efectivo','aceptado'),('202507090009908',1123456789,'12:08:40','2025-07-09','efectivo','en_camino'),('202507091022756',1020384343,'08:44:33','2025-07-09','Nequi','pendiente'),('202507091137552',1134567890,'00:32:15','2025-07-09','Nequi','pendiente');
/*!40000 ALTER TABLE `factura` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `inventario`
--

DROP TABLE IF EXISTS `inventario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `inventario` (
  `id_ingrediente` int NOT NULL AUTO_INCREMENT,
  `nombre_ingrediente` varchar(50) NOT NULL,
  `cantidad_disponible` decimal(10,2) NOT NULL DEFAULT '0.00',
  PRIMARY KEY (`id_ingrediente`),
  UNIQUE KEY `nombre_ingrediente` (`nombre_ingrediente`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `inventario`
--

LOCK TABLES `inventario` WRITE;
/*!40000 ALTER TABLE `inventario` DISABLE KEYS */;
INSERT INTO `inventario` VALUES (1,'Ají',99.00),(2,'Alcaparras',100.00),(3,'Arepa',90.00),(4,'Arepa de choclo',100.00),(5,'Arroz',100.00),(6,'Arroz con coco',100.00),(7,'Carne',100.00),(8,'Carne desmechada',100.00),(9,'Carne molida',100.00),(10,'Carne para hamburguesa',100.00),(11,'Cebolla',100.00),(12,'Cerdo',100.00),(13,'Cereal',100.00),(14,'Chicharrón',100.00),(15,'Chimichurri',100.00),(16,'Chocolate',100.00),(17,'Chorizo',100.00),(18,'Chuleta',100.00),(19,'Cilantro',100.00),(20,'Crema de leche',100.00),(21,'Empanada',100.00),(22,'Ensalada',100.00),(23,'Frijoles',100.00),(24,'Fruta',100.00),(25,'Gallina',100.00),(26,'Harina',100.00),(27,'Huevo',100.00),(28,'Huevos',100.00),(29,'Jamón',100.00),(30,'Leche',100.00),(31,'Lechuga',100.00),(32,'Lentejas',100.00),(33,'Mantequilla',100.00),(34,'Masa',100.00),(35,'Mazorca',100.00),(36,'Mermelada',100.00),(37,'Miel',100.00),(38,'Mojarra',100.00),(39,'Pan',100.00),(40,'Pan perro',100.00),(41,'Papa',100.00),(42,'Papa criolla',100.00),(43,'Patacón',100.00),(44,'Plátano',100.00),(45,'Plátano maduro',100.00),(46,'Pollo',100.00),(47,'Pollo desmechado',100.00),(48,'Queso',100.00),(49,'Queso costeño',100.00),(50,'Salchicha',100.00),(51,'Salsa de tomate',100.00),(52,'Salsas',100.00),(53,'Sobrebarriga',100.00),(54,'Tocineta',100.00),(55,'Tomate',100.00),(56,'Tortilla',100.00),(57,'Vegetales',100.00),(58,'Verduras',100.00),(59,'Yuca',100.00),(60,'Zanahoria',100.00);
/*!40000 ALTER TABLE `inventario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login` (
  `correo` varchar(100) NOT NULL,
  `contrasena` varchar(60) NOT NULL,
  `rol` enum('Cliente','Domiciliario','Administrador') NOT NULL,
  PRIMARY KEY (`correo`),
  CONSTRAINT `login_ibfk_1` FOREIGN KEY (`correo`) REFERENCES `persona` (`correo`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login`
--

LOCK TABLES `login` WRITE;
/*!40000 ALTER TABLE `login` DISABLE KEYS */;
INSERT INTO `login` VALUES ('andres.martinez@email.com','andres123','Domiciliario'),('carolina.bermudez@email.com','admin123','Administrador'),('daniela.suarez@email.com','daniela456','Domiciliario'),('david@gmail.com','','Cliente'),('isabela.reyes@email.com','isa101','Domiciliario'),('juliana.delgado@email.com','julidelgado','Cliente'),('lucia.ortiz@email.com','lucia2024','Cliente'),('mariana.castro@email.com','mariana321','Cliente'),('mateo.cardenas@email.com','mateo789','Domiciliario'),('samuel.luna@email.com','samuPass','Cliente'),('santiago.ramirez@email.com','santi789','Cliente'),('sebastian.moreno@email.com','sebas333','Cliente'),('tomas.vargas@email.com','tomaspass','Domiciliario'),('valentina.munoz@email.com','valen123','Cliente');
/*!40000 ALTER TABLE `login` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu` (
  `id_menu` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(60) NOT NULL,
  `descripcion` text,
  `precio` decimal(10,2) NOT NULL,
  `tipo_menu` enum('PlatoDelDia','Desayuno','ComidaRapida') NOT NULL,
  `incluye_sopa` tinyint(1) DEFAULT NULL,
  `con_cafe` tinyint(1) DEFAULT NULL,
  `acompanada_gaseosa` tinyint(1) DEFAULT NULL,
  `disponible` tinyint(1) DEFAULT '1',
  PRIMARY KEY (`id_menu`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'Bandeja Paisa','Arroz, frijoles, carne molida, huevo, plátano maduro, chorizo, chicharrón y arepa.',18000.00,'PlatoDelDia',1,0,1,1),(2,'Ajiaco Santafereño','Sopa con papa criolla, pollo desmechado, alcaparras y crema.',16000.00,'PlatoDelDia',1,1,0,1),(3,'Sancocho de Gallina','Caldo con gallina, plátano, yuca, papa y mazorca.',17000.00,'PlatoDelDia',1,0,1,1),(4,'Lentejas con Arroz y Huevo','Plato casero con lentejas, arroz, huevo frito y tajadas.',11000.00,'PlatoDelDia',1,0,0,1),(5,'Arroz con Pollo','Arroz amarillo con pollo desmechado, ensalada y papa.',12000.00,'PlatoDelDia',0,0,1,1),(6,'Sobrebarriga en Salsa','Carne en salsa criolla, arroz, papa y ensalada.',15000.00,'PlatoDelDia',0,0,1,1),(7,'Chuleta Valluna','Chuleta apanada, arroz, papas, ensalada.',14000.00,'PlatoDelDia',0,0,1,1),(8,'Frijoles Antioqueños','Frijoles con arroz, maduro, carne, arepa y huevo.',15000.00,'PlatoDelDia',1,0,0,1),(9,'Sudado de Pollo','Guiso con arroz, papa, yuca y ensalada.',12500.00,'PlatoDelDia',1,0,0,1),(10,'Pescado Frito con Patacón','Mojarra frita con arroz con coco, patacón y ensalada.',18000.00,'PlatoDelDia',0,0,1,1),(11,'Hamburguesa Clásica','Carne, lechuga, tomate, papas y salsas.',11000.00,'ComidaRapida',0,0,1,1),(12,'Perro Caliente Especial','Salchicha, queso, salsas, papas y tocineta.',9500.00,'ComidaRapida',0,0,1,1),(13,'Salchipapa Full','Papas con salchicha, carne, salsas y queso.',10000.00,'ComidaRapida',0,0,1,1),(14,'Arepa Rellena','Arepa con carne desmechada, queso y vegetales.',8500.00,'ComidaRapida',0,0,0,1),(15,'Wrap de Pollo','Tortilla con pollo, vegetales y salsas.',10500.00,'ComidaRapida',0,0,1,1),(16,'Pizza Personal','Pizza pequeña de jamón y queso.',12000.00,'ComidaRapida',0,0,1,1),(17,'Tacos Mixtos','Tortillas con carne, pollo, verduras y salsas.',11000.00,'ComidaRapida',0,0,1,1),(18,'Choripán','Chorizo con pan, chimichurri y papas.',9000.00,'ComidaRapida',0,0,1,1),(19,'Empanadas con Ají','3 empanadas de carne con ají casero.',5000.00,'ComidaRapida',0,0,0,1),(20,'Mazorcada','Mazorca con pollo, papas, queso y salsas.',13000.00,'ComidaRapida',0,0,1,1),(21,'Huevos Pericos con Arepa','Huevos con cebolla y tomate, acompañados con arepa.',7000.00,'Desayuno',0,1,0,1),(22,'Changua','Sopa de leche con huevo y cilantro.',8000.00,'Desayuno',1,1,0,1),(23,'Calentado Paisa','Frijoles refritos con arroz, huevo y arepa.',8500.00,'Desayuno',0,1,0,1),(24,'Tamales Tolimenses','Tamales con pollo, cerdo, vegetales y masa.',9500.00,'Desayuno',1,1,0,1),(25,'Arepa con Queso y Chocolate','Arepa con queso derretido y bebida caliente.',6000.00,'Desayuno',0,1,0,1),(26,'Pancakes con Miel','3 pancakes con mantequilla y miel.',7000.00,'Desayuno',0,1,0,1),(27,'Cereal con Fruta','Cereal con leche y frutas tropicales.',6500.00,'Desayuno',0,1,0,1),(28,'Tostadas con Mermelada','Pan tostado con mantequilla y mermelada.',5500.00,'Desayuno',0,1,0,1),(29,'Arepa de Choclo con Queso','Arepa dulce con queso costeño.',7500.00,'Desayuno',0,1,0,1),(30,'Huevos al Gusto con Pan','Huevos revueltos o fritos con pan.',7000.00,'Desayuno',0,1,0,1);
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu_ingredientes`
--

DROP TABLE IF EXISTS `menu_ingredientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu_ingredientes` (
  `id_menu` int NOT NULL,
  `id_ingrediente` int NOT NULL,
  `cantidad_necesaria` decimal(10,2) NOT NULL,
  PRIMARY KEY (`id_menu`,`id_ingrediente`),
  KEY `id_ingrediente` (`id_ingrediente`),
  CONSTRAINT `menu_ingredientes_ibfk_1` FOREIGN KEY (`id_menu`) REFERENCES `menu` (`id_menu`) ON DELETE CASCADE,
  CONSTRAINT `menu_ingredientes_ibfk_2` FOREIGN KEY (`id_ingrediente`) REFERENCES `inventario` (`id_ingrediente`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu_ingredientes`
--

LOCK TABLES `menu_ingredientes` WRITE;
/*!40000 ALTER TABLE `menu_ingredientes` DISABLE KEYS */;
INSERT INTO `menu_ingredientes` VALUES (1,3,1.00),(1,5,1.00),(1,9,1.00),(1,14,1.00),(1,17,1.00),(1,23,1.00),(1,27,1.00),(1,45,1.00),(2,2,1.00),(2,20,1.00),(2,42,1.00),(2,47,1.00),(3,25,1.00),(3,35,1.00),(3,41,1.00),(3,44,1.00),(3,59,1.00),(4,5,1.00),(4,27,1.00),(4,32,1.00),(4,45,1.00),(5,5,1.00),(5,22,1.00),(5,41,1.00),(5,47,1.00),(6,5,1.00),(6,22,1.00),(6,41,1.00),(6,53,1.00),(7,5,1.00),(7,18,1.00),(7,22,1.00),(7,41,1.00),(8,3,1.00),(8,5,1.00),(8,7,1.00),(8,23,1.00),(8,27,1.00),(8,45,1.00),(9,5,1.00),(9,22,1.00),(9,41,1.00),(9,46,1.00),(9,59,1.00),(10,6,1.00),(10,22,1.00),(10,38,1.00),(10,43,1.00),(11,10,1.00),(11,31,1.00),(11,52,1.00),(11,55,1.00),(12,40,1.00),(12,48,1.00),(12,50,1.00),(12,52,1.00),(12,54,1.00),(13,7,1.00),(13,48,1.00),(13,50,1.00),(13,52,1.00),(14,3,1.00),(14,8,1.00),(14,48,1.00),(14,57,1.00),(15,46,1.00),(15,52,1.00),(15,56,1.00),(15,57,1.00),(16,26,1.00),(16,29,1.00),(16,48,1.00),(17,7,1.00),(17,46,1.00),(17,52,1.00),(17,56,1.00),(17,58,1.00),(18,15,1.00),(18,17,1.00),(18,39,1.00),(19,1,1.00),(19,21,1.00),(20,35,1.00),(20,46,1.00),(20,48,1.00),(20,52,1.00),(21,3,1.00),(21,11,1.00),(21,28,1.00),(21,55,1.00),(22,19,1.00),(22,27,1.00),(22,30,1.00),(23,3,1.00),(23,5,1.00),(23,23,1.00),(23,27,1.00),(24,12,1.00),(24,34,1.00),(24,46,1.00),(24,57,1.00),(25,3,1.00),(25,16,1.00),(25,48,1.00),(26,26,1.00),(26,33,1.00),(26,37,1.00),(27,13,1.00),(27,24,1.00),(27,30,1.00),(28,33,1.00),(28,36,1.00),(28,39,1.00),(29,4,1.00),(29,49,1.00),(30,27,1.00),(30,39,1.00);
/*!40000 ALTER TABLE `menu_ingredientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `persona`
--

DROP TABLE IF EXISTS `persona`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `persona` (
  `numeroid` int NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `correo` varchar(100) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`numeroid`),
  UNIQUE KEY `correo` (`correo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `persona`
--

LOCK TABLES `persona` WRITE;
/*!40000 ALTER TABLE `persona` DISABLE KEYS */;
INSERT INTO `persona` VALUES (1012345678,'Valentina Andrea','Muñoz Ríos','valentina.munoz@email.com','3124567890','Calle 12 #45-67'),(1020384343,'David Santiago','Herrera Hernandez','david@gmail.com','300002211','kr 45d 34c 21 sur'),(1023456789,'Juan Esteban','González Quintero','juan.gonzalez@email.com','3115678901','Carrera 8 #20-50'),(1034567890,'Camila Sofía','Rodríguez Torres','camila.rodriguez@email.com','3102345678','Av. Siempre Viva #123'),(1045678901,'Santiago David','Ramírez Ruiz','santiago.ramirez@email.com','3133456789','Calle 10 #22-33'),(1056789012,'Mariana Isabel','Castro Peña','mariana.castro@email.com','3121122334','Transversal 4 #56-78'),(1067890123,'Andrés Felipe','Martínez Mejía','andres.martinez@email.com','3113344556','Calle 33 #15-44'),(1078901234,'Daniela Alejandra','Suárez Castaño','daniela.suarez@email.com','3145566778','Carrera 10 #22-11'),(1089012345,'Mateo Alejandro','Cárdenas Hoyos','mateo.cardenas@email.com','3109988776','Calle 45 #34-56'),(1090123456,'Isabela Lucía','Reyes Acosta','isabela.reyes@email.com','3156677889','Cra. 15 #12-90'),(1101234567,'Tomás Eduardo','Vargas Salazar','tomas.vargas@email.com','3167788990','Av. Suba #110-23'),(1112345678,'Lucía Fernanda','Ortiz Herrera','lucia.ortiz@email.com','3103214567','Calle 1 #2-3'),(1123456789,'Sebastián Andrés','Moreno Gil','sebastian.moreno@email.com','3125432109','Cra. 9 #13-14'),(1134567890,'Juliana','Delgado Pineda','juliana.delgado@email.com','Transv. 17 #89-12','juliana.delgado@email.com'),(1145678901,'Samuel Nicolás','Luna Valencia','samuel.luna@email.com','3142233445','Calle 50 #30-10'),(1156789012,'Carolina Andrea','Bermúdez Lozano','carolina.bermudez@email.com','3161122334','Cra. 40 #80-20');
/*!40000 ALTER TABLE `persona` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `venta`
--

DROP TABLE IF EXISTS `venta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `venta` (
  `id_venta` varchar(50) NOT NULL,
  `id_domiciliario` int DEFAULT NULL,
  `estado` enum('pendiente','preparacion','en_camino','entregado','cancelado') DEFAULT 'pendiente',
  `id_factura` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id_venta`),
  KEY `id_factura_idx` (`id_factura`),
  CONSTRAINT `id_factura` FOREIGN KEY (`id_factura`) REFERENCES `factura` (`id_factura`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `venta`
--

LOCK TABLES `venta` WRITE;
/*!40000 ALTER TABLE `venta` DISABLE KEYS */;
INSERT INTO `venta` VALUES ('V130661',1067890123,'en_camino','202507090009908'),('V945587',1067890123,'en_camino','202507080008112');
/*!40000 ALTER TABLE `venta` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-07-09 12:17:21
