CREATE DATABASE  IF NOT EXISTS `hossain` /*!40100 DEFAULT CHARACTER SET utf8mb3 */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `hossain`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: hossain
-- ------------------------------------------------------
-- Server version	8.0.46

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
-- Table structure for table `administrator`
--

DROP TABLE IF EXISTS `administrator`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `administrator` (
  `user_id` int unsigned NOT NULL,
  PRIMARY KEY (`user_id`),
  CONSTRAINT `Admin_User` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `administrator`
--

LOCK TABLES `administrator` WRITE;
/*!40000 ALTER TABLE `administrator` DISABLE KEYS */;
INSERT INTO `administrator` VALUES (1),(8),(18);
/*!40000 ALTER TABLE `administrator` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `album`
--

DROP TABLE IF EXISTS `album`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `album` (
  `album_id` int unsigned NOT NULL AUTO_INCREMENT,
  `title` varchar(45) NOT NULL,
  `release` date NOT NULL,
  `genre` varchar(45) DEFAULT NULL,
  `label` varchar(45) NOT NULL,
  PRIMARY KEY (`album_id`)
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `album`
--

LOCK TABLES `album` WRITE;
/*!40000 ALTER TABLE `album` DISABLE KEYS */;
INSERT INTO `album` VALUES (1,'1989','2014-10-27','Pop','Big Machine Records'),(2,'Divide','2017-03-03','Pop','Asylum Records'),(3,'24K Magic','2016-11-18','R&B','Atlantic Records'),(4,'21','2011-01-24','Soul Pop','XL Recordings'),(5,'After Hours','2020-03-20','R&B','XO Records'),(6,'When We All Fall Asleep','2019-03-29','Electropop','Darkroom'),(7,'Hollywoods Bleeding','2019-09-06','Hip Hop','Republic Records'),(8,'DAMN.','2017-04-14','Hip Hop','Top Dawg Entertainment'),(9,'Jolene','1974-02-04','Country','RCA Records'),(10,'Goodbye Yellow Brick Road','1973-10-05','Rock','MCA Records'),(11,'Abbey Road','1969-09-26','Rock','Apple Records'),(12,'A Night at the Opera','1975-11-21','Rock','EMI Records'),(13,'Nevermind','1991-09-24','Grunge','DGC Records'),(14,'Rumours','1977-02-04','Rock','Warner Records'),(15,'A Rush of Blood to the Head','2002-08-26','Alternative Rock','Parlophone'),(16,'Night Visions','2012-09-04','Alternative Rock','Interscope Records'),(17,'Songs About Jane','2002-06-25','Pop Rock','Octone Records'),(18,'American Idiot','2004-09-21','Punk Rock','Reprise Records'),(19,'Hybrid Theory','2000-10-24','Nu Metal','Warner Records'),(20,'The Colour and the Shape','1997-05-20','Alternative Rock','Capitol Records'),(21,'The Rise and Fall of Ziggy Stardust','1972-06-16','Glam Rock','RCA Records'),(22,'Lemonade','2016-04-23','R&B','Parkwood Entertainment'),(23,'Fine Line','2019-12-13','Pop Rock','Columbia Records'),(24,'Plastic Hearts','2020-11-27','Rock','RCA Records'),(25,'Love Angel Music Baby','2004-11-23','Dance Pop','Interscope Records');
/*!40000 ALTER TABLE `album` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `artist`
--

DROP TABLE IF EXISTS `artist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artist` (
  `artist_id` int unsigned NOT NULL AUTO_INCREMENT,
  `state` varchar(45) DEFAULT NULL,
  `country` varchar(45) NOT NULL,
  PRIMARY KEY (`artist_id`)
) ENGINE=InnoDB AUTO_INCREMENT=41 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artist`
--

LOCK TABLES `artist` WRITE;
/*!40000 ALTER TABLE `artist` DISABLE KEYS */;
INSERT INTO `artist` VALUES (1,'Pennsylvania','United States'),(2,'West Yorkshire','United Kingdom'),(3,'Hawaii','United States'),(4,'London','United Kingdom'),(5,'Ontario','Canada'),(6,'California','United States'),(7,'New York','United States'),(8,'California','United States'),(9,'Tennessee','United States'),(10,'Middlesex','United Kingdom'),(11,'Merseyside','United Kingdom'),(12,'London','United Kingdom'),(13,'Washington','United States'),(14,'London','United Kingdom'),(15,'London','United Kingdom'),(16,'Nevada','United States'),(17,'California','United States'),(18,'California','United States'),(19,'California','United States'),(20,'Washington','United States'),(21,'Zanzibar','Tanzania'),(22,'Merseyside','United Kingdom'),(23,'Merseyside','United Kingdom'),(24,'Merseyside','United Kingdom'),(25,'Merseyside','United Kingdom'),(26,'London','United Kingdom'),(27,'Northumberland','United Kingdom'),(28,'Texas','United States'),(29,'Worcestershire','United Kingdom'),(30,'Tennessee','United States'),(31,'Merseyside','United Kingdom'),(32,'Merseyside','United Kingdom'),(33,'California','United States'),(34,'Mississippi','United States'),(35,'Washington','United States'),(36,'Northamptonshire','United Kingdom'),(37,'Arizona','United States'),(38,'Surrey','United Kingdom'),(39,'London','United Kingdom'),(40,'Tennessee','United States');
/*!40000 ALTER TABLE `artist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `artist_has_song`
--

DROP TABLE IF EXISTS `artist_has_song`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artist_has_song` (
  `artist_id` int unsigned NOT NULL,
  `song_id` int unsigned NOT NULL,
  PRIMARY KEY (`artist_id`,`song_id`),
  KEY `Has_Song_idx` (`song_id`),
  CONSTRAINT `Artist` FOREIGN KEY (`artist_id`) REFERENCES `artist` (`artist_id`),
  CONSTRAINT `Has_Song` FOREIGN KEY (`song_id`) REFERENCES `song` (`song_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `artist_has_song`
--

LOCK TABLES `artist_has_song` WRITE;
/*!40000 ALTER TABLE `artist_has_song` DISABLE KEYS */;
INSERT INTO `artist_has_song` VALUES (1,1),(1,2),(1,3),(1,4),(1,5),(1,6),(2,7),(2,8),(2,9),(2,10),(2,11),(2,12),(3,13),(3,14),(3,15),(3,16),(3,17),(3,18),(4,19),(4,20),(4,21),(4,22),(4,23),(4,24),(5,25),(5,26),(5,27),(5,28),(5,29),(5,30),(6,31),(6,32),(6,33),(6,34),(6,35),(6,36),(7,37),(7,38),(7,39),(7,40),(7,41),(7,42),(8,43),(8,44),(8,45),(8,46),(8,47),(8,48),(9,49),(9,50),(9,51),(9,52),(9,53),(9,54),(10,55),(10,56),(10,57),(10,58),(10,59),(10,60),(11,61),(11,62),(11,63),(11,64),(11,65),(11,66),(12,67),(12,68),(12,69),(12,70),(12,71),(12,72),(13,73),(13,74),(13,75),(13,76),(13,77),(13,78),(14,79),(14,80),(14,81),(14,82),(14,83),(14,84),(15,85),(15,86),(15,87),(15,88),(15,89),(15,90),(16,91),(16,92),(16,93),(16,94),(16,95),(16,96),(17,97),(17,98),(17,99),(17,100),(17,101),(17,102),(18,103),(18,104),(18,105),(18,106),(18,107),(18,108),(19,109),(19,110),(19,111),(19,112),(19,113),(19,114),(20,115),(20,116),(20,117),(20,118),(20,119),(20,120),(21,121),(21,122),(21,123),(21,124),(21,125),(21,126),(22,127),(22,128),(22,129),(22,130),(22,131),(22,132),(23,133),(23,134),(23,135),(23,136),(23,137),(23,138),(24,139),(24,140),(24,141),(24,142),(24,143),(24,144),(25,145),(25,146),(25,147),(25,148),(25,149),(25,150);
/*!40000 ALTER TABLE `artist_has_song` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `award`
--

DROP TABLE IF EXISTS `award`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `award` (
  `award_id` int unsigned NOT NULL AUTO_INCREMENT,
  `song_id` int unsigned NOT NULL,
  `name` varchar(60) DEFAULT NULL,
  `year` smallint unsigned NOT NULL,
  PRIMARY KEY (`award_id`),
  KEY `Song_ID_idx` (`song_id`),
  CONSTRAINT `Awarded_Song` FOREIGN KEY (`song_id`) REFERENCES `song` (`song_id`)
) ENGINE=InnoDB AUTO_INCREMENT=61 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `award`
--

LOCK TABLES `award` WRITE;
/*!40000 ALTER TABLE `award` DISABLE KEYS */;
INSERT INTO `award` VALUES (31,2,'MTV Video Music Award - Best Pop Video',2015),(32,2,'BMI Pop Award',2016),(33,5,'Peoples Choice Award - Favorite Song',2015),(34,10,'iHeartRadio Music Award - Song of the Year',2018),(35,16,'Grammy Award - Song of the Year',2018),(36,16,'Grammy Award - Best R&B Song',2018),(37,16,'Grammy Award - Best R&B Performance',2018),(38,19,'Grammy Award - Record of the Year',2012),(39,19,'Grammy Award - Song of the Year',2012),(40,19,'Grammy Award - Best Short Form Music Video',2012),(41,29,'Billboard Music Award - Top Hot 100 Song',2021),(42,29,'Billboard Music Award - Top Radio Song',2021),(43,31,'Grammy Award - Record of the Year',2020),(44,31,'Grammy Award - Song of the Year',2020),(45,31,'MTV Video Music Award - Best Editing',2019),(46,42,'Billboard Music Award - Top Rap Song',2020),(47,49,'Grammy Hall of Fame',2014),(48,54,'Grammy Hall of Fame',2007),(49,61,'Grammy Hall of Fame',2019),(50,62,'Grammy Hall of Fame',1999),(51,73,'Grammy Hall of Fame',2017),(52,73,'MTV Video Music Award - Best Alternative Video',1992),(53,80,'Grammy Hall of Fame',2018),(54,89,'Grammy Award - Record of the Year',2004),(55,91,'Grammy Award - Best Rock Performance',2014),(56,98,'Grammy Award - Best Pop Performance by a Duo or Group',2006),(57,106,'Grammy Award - Record of the Year',2006),(58,113,'Grammy Award - Best Hard Rock Performance',2002),(59,128,'MTV Video Music Award - Best Female Video',2016),(60,134,'Grammy Award - Best Pop Solo Performance',2021);
/*!40000 ALTER TABLE `award` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `group`
--

DROP TABLE IF EXISTS `group`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `group` (
  `artist_id` int unsigned NOT NULL,
  `name` varchar(45) NOT NULL,
  PRIMARY KEY (`artist_id`),
  UNIQUE KEY `name_UNIQUE` (`name`),
  CONSTRAINT `Group_Artist` FOREIGN KEY (`artist_id`) REFERENCES `artist` (`artist_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `group`
--

LOCK TABLES `group` WRITE;
/*!40000 ALTER TABLE `group` DISABLE KEYS */;
INSERT INTO `group` VALUES (15,'Coldplay'),(14,'Fleetwood Mac'),(20,'Foo Fighters'),(18,'Green Day'),(16,'Imagine Dragons'),(19,'Linkin Park'),(17,'Maroon 5'),(13,'Nirvana'),(12,'Queen'),(11,'The Beatles');
/*!40000 ALTER TABLE `group` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `group_has_artist`
--

DROP TABLE IF EXISTS `group_has_artist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `group_has_artist` (
  `group` varchar(45) NOT NULL,
  `artist` varchar(45) NOT NULL,
  PRIMARY KEY (`group`,`artist`),
  KEY `Artist_idx` (`artist`),
  CONSTRAINT `Group` FOREIGN KEY (`group`) REFERENCES `group` (`name`),
  CONSTRAINT `Has_Artist` FOREIGN KEY (`artist`) REFERENCES `solo_artist` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `group_has_artist`
--

LOCK TABLES `group_has_artist` WRITE;
/*!40000 ALTER TABLE `group_has_artist` DISABLE KEYS */;
INSERT INTO `group_has_artist` VALUES ('Queen','Freddie Mercury'),('The Beatles','George Harrison'),('The Beatles','John Lennon'),('The Beatles','Paul McCartney'),('The Beatles','Ringo Starr'),('Fleetwood Mac','Stevie Nicks');
/*!40000 ALTER TABLE `group_has_artist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `member`
--

DROP TABLE IF EXISTS `member`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `member` (
  `user_id` int unsigned NOT NULL,
  `plan` varchar(45) NOT NULL,
  PRIMARY KEY (`user_id`),
  KEY `Member_User_idx` (`plan`),
  CONSTRAINT `Subscription` FOREIGN KEY (`plan`) REFERENCES `subscription` (`name`),
  CONSTRAINT `User` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member`
--

LOCK TABLES `member` WRITE;
/*!40000 ALTER TABLE `member` DISABLE KEYS */;
INSERT INTO `member` VALUES (2,'Single'),(3,'Single'),(5,'Single'),(6,'Single'),(9,'Single'),(11,'Single'),(12,'Single'),(14,'Single'),(16,'Single'),(17,'Single'),(21,'Single'),(4,'Triple'),(7,'Triple'),(10,'Triple'),(13,'Triple'),(15,'Triple'),(19,'Triple'),(20,'Triple');
/*!40000 ALTER TABLE `member` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `playlist`
--

DROP TABLE IF EXISTS `playlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlist` (
  `playlist_id` int unsigned NOT NULL AUTO_INCREMENT,
  `user_id` int unsigned NOT NULL,
  `name` varchar(45) NOT NULL,
  `created` datetime NOT NULL,
  PRIMARY KEY (`playlist_id`),
  KEY `Playlist_User_ID` (`user_id`),
  CONSTRAINT `Playlist_User_ID` FOREIGN KEY (`user_id`) REFERENCES `member` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist`
--

LOCK TABLES `playlist` WRITE;
/*!40000 ALTER TABLE `playlist` DISABLE KEYS */;
/*!40000 ALTER TABLE `playlist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `playlist_contains`
--

DROP TABLE IF EXISTS `playlist_contains`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlist_contains` (
  `playlist_id` int unsigned NOT NULL,
  `song_id` int unsigned NOT NULL,
  PRIMARY KEY (`playlist_id`,`song_id`),
  KEY `Song_ID_idx` (`song_id`),
  CONSTRAINT `Playlist_ID` FOREIGN KEY (`playlist_id`) REFERENCES `playlist` (`playlist_id`),
  CONSTRAINT `Song_ID` FOREIGN KEY (`song_id`) REFERENCES `song` (`song_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist_contains`
--

LOCK TABLES `playlist_contains` WRITE;
/*!40000 ALTER TABLE `playlist_contains` DISABLE KEYS */;
/*!40000 ALTER TABLE `playlist_contains` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `solo_artist`
--

DROP TABLE IF EXISTS `solo_artist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solo_artist` (
  `artist_id` int unsigned NOT NULL,
  `name` varchar(45) NOT NULL,
  PRIMARY KEY (`artist_id`),
  UNIQUE KEY `name_UNIQUE` (`name`),
  CONSTRAINT `Solo_Artist` FOREIGN KEY (`artist_id`) REFERENCES `artist` (`artist_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `solo_artist`
--

LOCK TABLES `solo_artist` WRITE;
/*!40000 ALTER TABLE `solo_artist` DISABLE KEYS */;
INSERT INTO `solo_artist` VALUES (4,'Adele'),(28,'Beyoncé'),(6,'Billie Eilish'),(3,'Bruno Mars'),(35,'Chris Cornell'),(26,'David Bowie'),(9,'Dolly Parton'),(2,'Ed Sheeran'),(10,'Elton John'),(21,'Freddie Mercury'),(24,'George Harrison'),(33,'Gwen Stefani'),(29,'Harry Styles'),(34,'Hayley Williams'),(22,'John Lennon'),(40,'Justin Timberlake'),(8,'Kendrick Lamar'),(31,'Liam Gallagher'),(30,'Miley Cyrus'),(32,'Noel Gallagher'),(23,'Paul McCartney'),(38,'Peter Gabriel'),(39,'Phil Collins'),(7,'Post Malone'),(25,'Ringo Starr'),(37,'Stevie Nicks'),(27,'Sting'),(1,'Taylor Swift'),(5,'The Weeknd'),(36,'Thom Yorke');
/*!40000 ALTER TABLE `solo_artist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `song`
--

DROP TABLE IF EXISTS `song`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `song` (
  `song_id` int unsigned NOT NULL AUTO_INCREMENT,
  `title` varchar(45) NOT NULL,
  `release` date NOT NULL,
  `genre` varchar(45) DEFAULT NULL,
  `duration` time NOT NULL,
  `url` varchar(90) DEFAULT NULL,
  `streams` int unsigned NOT NULL DEFAULT '0',
  `album_id` int unsigned NOT NULL,
  PRIMARY KEY (`song_id`),
  KEY `Album_ID_idx` (`album_id`),
  CONSTRAINT `Album_ID` FOREIGN KEY (`album_id`) REFERENCES `album` (`album_id`)
) ENGINE=InnoDB AUTO_INCREMENT=151 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `song`
--

LOCK TABLES `song` WRITE;
/*!40000 ALTER TABLE `song` DISABLE KEYS */;
INSERT INTO `song` VALUES (1,'Welcome to New York','2014-10-27','Pop','00:03:32','https://www.youtube.com/results?search_query=Taylor+Swift+Welcome+to+New+York',0,1),(2,'Blank Space','2014-10-27','Pop','00:03:51','https://www.youtube.com/results?search_query=Taylor+Swift+Blank+Space',0,1),(3,'Style','2014-10-27','Pop','00:03:51','https://www.youtube.com/results?search_query=Taylor+Swift+Style',0,1),(4,'Out of the Woods','2014-10-27','Pop','00:03:55','https://www.youtube.com/results?search_query=Taylor+Swift+Out+of+the+Woods',0,1),(5,'Shake It Off','2014-10-27','Pop','00:03:39','https://www.youtube.com/results?search_query=Taylor+Swift+Shake+It+Off',0,1),(6,'Wildest Dreams','2014-10-27','Pop','00:03:40','https://www.youtube.com/results?search_query=Taylor+Swift+Wildest+Dreams',0,1),(7,'Eraser','2017-03-03','Pop','00:03:47','https://www.youtube.com/results?search_query=Ed+Sheeran+Eraser',0,2),(8,'Castle on the Hill','2017-03-03','Pop Rock','00:04:21','https://www.youtube.com/results?search_query=Ed+Sheeran+Castle+on+the+Hill',0,2),(9,'Dive','2017-03-03','Pop','00:03:58','https://www.youtube.com/results?search_query=Ed+Sheeran+Dive',0,2),(10,'Shape of You','2017-03-03','Pop','00:03:53','https://www.youtube.com/results?search_query=Ed+Sheeran+Shape+of+You',0,2),(11,'Perfect','2017-03-03','Pop','00:04:23','https://www.youtube.com/results?search_query=Ed+Sheeran+Perfect',0,2),(12,'Galway Girl','2017-03-03','Folk Pop','00:02:50','https://www.youtube.com/results?search_query=Ed+Sheeran+Galway+Girl',0,2),(13,'24K Magic','2016-11-18','Funk','00:03:46','https://www.youtube.com/results?search_query=Bruno+Mars+24K+Magic',0,3),(14,'Chunky','2016-11-18','R&B','00:03:06','https://www.youtube.com/results?search_query=Bruno+Mars+Chunky',0,3),(15,'Perm','2016-11-18','Funk','00:03:30','https://www.youtube.com/results?search_query=Bruno+Mars+Perm',0,3),(16,'Thats What I Like','2016-11-18','R&B','00:03:26','https://www.youtube.com/results?search_query=Bruno+Mars+Thats+What+I+Like',0,3),(17,'Versace on the Floor','2016-11-18','R&B','00:04:21','https://www.youtube.com/results?search_query=Bruno+Mars+Versace+on+the+Floor',0,3),(18,'Finesse','2016-11-18','New Jack Swing','00:03:10','https://www.youtube.com/results?search_query=Bruno+Mars+Finesse',0,3),(19,'Rolling in the Deep','2011-01-24','Soul','00:03:48','https://www.youtube.com/results?search_query=Adele+Rolling+in+the+Deep',0,4),(20,'Rumour Has It','2011-01-24','Pop','00:03:43','https://www.youtube.com/results?search_query=Adele+Rumour+Has+It',0,4),(21,'Turning Tables','2011-01-24','Soul','00:04:10','https://www.youtube.com/results?search_query=Adele+Turning+Tables',0,4),(22,'Dont You Remember','2011-01-24','Soul','00:04:03','https://www.youtube.com/results?search_query=Adele+Dont+You+Remember',0,4),(23,'Set Fire to the Rain','2011-01-24','Pop','00:04:02','https://www.youtube.com/results?search_query=Adele+Set+Fire+to+the+Rain',0,4),(24,'Someone Like You','2011-01-24','Soul','00:04:45','https://www.youtube.com/results?search_query=Adele+Someone+Like+You',0,4),(25,'Alone Again','2020-03-20','R&B','00:04:10','https://www.youtube.com/results?search_query=The+Weeknd+Alone+Again',0,5),(26,'Too Late','2020-03-20','R&B','00:03:59','https://www.youtube.com/results?search_query=The+Weeknd+Too+Late',0,5),(27,'Hardest to Love','2020-03-20','R&B','00:03:31','https://www.youtube.com/results?search_query=The+Weeknd+Hardest+to+Love',0,5),(28,'Scared to Live','2020-03-20','Pop','00:03:11','https://www.youtube.com/results?search_query=The+Weeknd+Scared+to+Live',0,5),(29,'Blinding Lights','2020-03-20','Synth Pop','00:03:20','https://www.youtube.com/results?search_query=The+Weeknd+Blinding+Lights',0,5),(30,'In Your Eyes','2020-03-20','Synth Pop','00:03:57','https://www.youtube.com/results?search_query=The+Weeknd+In+Your+Eyes',0,5),(31,'Bad Guy','2019-03-29','Electropop','00:03:14','https://www.youtube.com/results?search_query=Billie+Eilish+Bad+Guy',0,6),(32,'Xanny','2019-03-29','Electropop','00:04:03','https://www.youtube.com/results?search_query=Billie+Eilish+Xanny',0,6),(33,'You Should See Me in a Crown','2019-03-29','Electropop','00:03:00','https://www.youtube.com/results?search_query=Billie+Eilish+You+Should+See+Me+in+a+Crown',0,6),(34,'All the Good Girls Go to Hell','2019-03-29','Electropop','00:02:48','https://www.youtube.com/results?search_query=Billie+Eilish+All+the+Good+Girls+Go+to+Hell',0,6),(35,'Wish You Were Gay','2019-03-29','Pop','00:03:41','https://www.youtube.com/results?search_query=Billie+Eilish+Wish+You+Were+Gay',0,6),(36,'When the Partys Over','2019-03-29','Pop','00:03:16','https://www.youtube.com/results?search_query=Billie+Eilish+When+the+Partys+Over',0,6),(37,'Hollywoods Bleeding','2019-09-06','Hip Hop','00:02:36','https://www.youtube.com/results?search_query=Post+Malone+Hollywoods+Bleeding',0,7),(38,'Saint Tropez','2019-09-06','Hip Hop','00:02:30','https://www.youtube.com/results?search_query=Post+Malone+Saint+Tropez',0,7),(39,'Circles','2019-09-06','Pop Rock','00:03:35','https://www.youtube.com/results?search_query=Post+Malone+Circles',0,7),(40,'Die for Me','2019-09-06','Hip Hop','00:04:05','https://www.youtube.com/results?search_query=Post+Malone+Die+for+Me',0,7),(41,'Allergic','2019-09-06','Pop Rock','00:02:36','https://www.youtube.com/results?search_query=Post+Malone+Allergic',0,7),(42,'Sunflower','2019-09-06','Pop','00:02:38','https://www.youtube.com/results?search_query=Post+Malone+Sunflower',0,7),(43,'Blood','2017-04-14','Hip Hop','00:01:58','https://www.youtube.com/results?search_query=Kendrick+Lamar+BLOOD',0,8),(44,'DNA','2017-04-14','Hip Hop','00:03:05','https://www.youtube.com/results?search_query=Kendrick+Lamar+DNA',0,8),(45,'Yah','2017-04-14','Hip Hop','00:02:40','https://www.youtube.com/results?search_query=Kendrick+Lamar+YAH',0,8),(46,'Element','2017-04-14','Hip Hop','00:03:28','https://www.youtube.com/results?search_query=Kendrick+Lamar+ELEMENT',0,8),(47,'Feel','2017-04-14','Hip Hop','00:03:34','https://www.youtube.com/results?search_query=Kendrick+Lamar+FEEL',0,8),(48,'Loyalty','2017-04-14','Hip Hop','00:03:47','https://www.youtube.com/results?search_query=Kendrick+Lamar+LOYALTY',0,8),(49,'Jolene','1974-02-04','Country','00:02:42','https://www.youtube.com/results?search_query=Dolly+Parton+Jolene',0,9),(50,'When Someone Wants to Leave','1974-02-04','Country','00:02:04','https://www.youtube.com/results?search_query=Dolly+Parton+When+Someone+Wants+to+Leave',0,9),(51,'River of Happiness','1974-02-04','Country','00:02:18','https://www.youtube.com/results?search_query=Dolly+Parton+River+of+Happiness',0,9),(52,'Early Morning Breeze','1974-02-04','Country','00:02:48','https://www.youtube.com/results?search_query=Dolly+Parton+Early+Morning+Breeze',0,9),(53,'Highlight of the Night','1974-02-04','Country','00:03:12','https://www.youtube.com/results?search_query=Dolly+Parton+Highlight+of+the+Night',0,9),(54,'I Will Always Love You','1974-02-04','Country','00:02:55','https://www.youtube.com/results?search_query=Dolly+Parton+I+Will+Always+Love+You',0,9),(55,'Funeral for a Friend Love Lies Bleeding','1973-10-05','Rock','00:11:08','https://www.youtube.com/results?search_query=Elton+John+Funeral+for+a+Friend',0,10),(56,'Candle in the Wind','1973-10-05','Rock','00:03:50','https://www.youtube.com/results?search_query=Elton+John+Candle+in+the+Wind',0,10),(57,'Bennie and the Jets','1973-10-05','Glam Rock','00:05:23','https://www.youtube.com/results?search_query=Elton+John+Bennie+and+the+Jets',0,10),(58,'Goodbye Yellow Brick Road','1973-10-05','Pop Rock','00:03:14','https://www.youtube.com/results?search_query=Elton+John+Goodbye+Yellow+Brick+Road',0,10),(59,'This Song Has No Title','1973-10-05','Rock','00:02:23','https://www.youtube.com/results?search_query=Elton+John+This+Song+Has+No+Title',0,10),(60,'Grey Seal','1973-10-05','Rock','00:04:00','https://www.youtube.com/results?search_query=Elton+John+Grey+Seal',0,10),(61,'Come Together','1969-09-26','Rock','00:04:20','https://www.youtube.com/results?search_query=The+Beatles+Come+Together',0,11),(62,'Something','1969-09-26','Rock','00:03:03','https://www.youtube.com/results?search_query=The+Beatles+Something',0,11),(63,'Maxwells Silver Hammer','1969-09-26','Pop Rock','00:03:27','https://www.youtube.com/results?search_query=The+Beatles+Maxwells+Silver+Hammer',0,11),(64,'Oh Darling','1969-09-26','Rock','00:03:27','https://www.youtube.com/results?search_query=The+Beatles+Oh+Darling',0,11),(65,'Octopuss Garden','1969-09-26','Rock','00:02:51','https://www.youtube.com/results?search_query=The+Beatles+Octopuss+Garden',0,11),(66,'I Want You Shes So Heavy','1969-09-26','Rock','00:07:47','https://www.youtube.com/results?search_query=The+Beatles+I+Want+You',0,11),(67,'Death on Two Legs','1975-11-21','Hard Rock','00:03:43','https://www.youtube.com/results?search_query=Queen+Death+on+Two+Legs',0,12),(68,'Lazing on a Sunday Afternoon','1975-11-21','Rock','00:01:07','https://www.youtube.com/results?search_query=Queen+Lazing+on+a+Sunday+Afternoon',0,12),(69,'Im in Love with My Car','1975-11-21','Rock','00:03:05','https://www.youtube.com/results?search_query=Queen+Im+in+Love+with+My+Car',0,12),(70,'Youre My Best Friend','1975-11-21','Pop Rock','00:02:52','https://www.youtube.com/results?search_query=Queen+Youre+My+Best+Friend',0,12),(71,'39','1975-11-21','Folk Rock','00:03:30','https://www.youtube.com/results?search_query=Queen+39',0,12),(72,'Love of My Life','1975-11-21','Rock','00:03:39','https://www.youtube.com/results?search_query=Queen+Love+of+My+Life',0,12),(73,'Smells Like Teen Spirit','1991-09-24','Grunge','00:05:01','https://www.youtube.com/results?search_query=Nirvana+Smells+Like+Teen+Spirit',0,13),(74,'In Bloom','1991-09-24','Grunge','00:04:15','https://www.youtube.com/results?search_query=Nirvana+In+Bloom',0,13),(75,'Come as You Are','1991-09-24','Grunge','00:03:39','https://www.youtube.com/results?search_query=Nirvana+Come+as+You+Are',0,13),(76,'Breed','1991-09-24','Grunge','00:03:03','https://www.youtube.com/results?search_query=Nirvana+Breed',0,13),(77,'Lithium','1991-09-24','Grunge','00:04:17','https://www.youtube.com/results?search_query=Nirvana+Lithium',0,13),(78,'Polly','1991-09-24','Grunge','00:02:57','https://www.youtube.com/results?search_query=Nirvana+Polly',0,13),(79,'Second Hand News','1977-02-04','Rock','00:02:43','https://www.youtube.com/results?search_query=Fleetwood+Mac+Second+Hand+News',0,14),(80,'Dreams','1977-02-04','Soft Rock','00:04:17','https://www.youtube.com/results?search_query=Fleetwood+Mac+Dreams',0,14),(81,'Never Going Back Again','1977-02-04','Folk Rock','00:02:14','https://www.youtube.com/results?search_query=Fleetwood+Mac+Never+Going+Back+Again',0,14),(82,'Dont Stop','1977-02-04','Rock','00:03:11','https://www.youtube.com/results?search_query=Fleetwood+Mac+Dont+Stop',0,14),(83,'Go Your Own Way','1977-02-04','Rock','00:03:43','https://www.youtube.com/results?search_query=Fleetwood+Mac+Go+Your+Own+Way',0,14),(84,'Songbird','1977-02-04','Soft Rock','00:03:20','https://www.youtube.com/results?search_query=Fleetwood+Mac+Songbird',0,14),(85,'Politik','2002-08-26','Alternative Rock','00:05:18','https://www.youtube.com/results?search_query=Coldplay+Politik',0,15),(86,'In My Place','2002-08-26','Alternative Rock','00:03:48','https://www.youtube.com/results?search_query=Coldplay+In+My+Place',0,15),(87,'God Put a Smile Upon Your Face','2002-08-26','Alternative Rock','00:04:57','https://www.youtube.com/results?search_query=Coldplay+God+Put+a+Smile+Upon+Your+Face',0,15),(88,'The Scientist','2002-08-26','Alternative Rock','00:05:09','https://www.youtube.com/results?search_query=Coldplay+The+Scientist',0,15),(89,'Clocks','2002-08-26','Alternative Rock','00:05:07','https://www.youtube.com/results?search_query=Coldplay+Clocks',0,15),(90,'Daylight','2002-08-26','Alternative Rock','00:05:27','https://www.youtube.com/results?search_query=Coldplay+Daylight',0,15),(91,'Radioactive','2012-09-04','Alternative Rock','00:03:06','https://www.youtube.com/results?search_query=Imagine+Dragons+Radioactive',0,16),(92,'Tiptoe','2012-09-04','Alternative Rock','00:03:14','https://www.youtube.com/results?search_query=Imagine+Dragons+Tiptoe',0,16),(93,'Its Time','2012-09-04','Indie Rock','00:04:00','https://www.youtube.com/results?search_query=Imagine+Dragons+Its+Time',0,16),(94,'Demons','2012-09-04','Alternative Rock','00:02:57','https://www.youtube.com/results?search_query=Imagine+Dragons+Demons',0,16),(95,'On Top of the World','2012-09-04','Indie Pop','00:03:12','https://www.youtube.com/results?search_query=Imagine+Dragons+On+Top+of+the+World',0,16),(96,'Amsterdam','2012-09-04','Alternative Rock','00:04:01','https://www.youtube.com/results?search_query=Imagine+Dragons+Amsterdam',0,16),(97,'Harder to Breathe','2002-06-25','Pop Rock','00:02:53','https://www.youtube.com/results?search_query=Maroon+5+Harder+to+Breathe',0,17),(98,'This Love','2002-06-25','Pop Rock','00:03:26','https://www.youtube.com/results?search_query=Maroon+5+This+Love',0,17),(99,'Shiver','2002-06-25','Pop Rock','00:03:00','https://www.youtube.com/results?search_query=Maroon+5+Shiver',0,17),(100,'She Will Be Loved','2002-06-25','Pop Rock','00:04:17','https://www.youtube.com/results?search_query=Maroon+5+She+Will+Be+Loved',0,17),(101,'Tangled','2002-06-25','Pop Rock','00:03:18','https://www.youtube.com/results?search_query=Maroon+5+Tangled',0,17),(102,'The Sun','2002-06-25','Pop Rock','00:04:11','https://www.youtube.com/results?search_query=Maroon+5+The+Sun',0,17),(103,'American Idiot','2004-09-21','Punk Rock','00:02:54','https://www.youtube.com/results?search_query=Green+Day+American+Idiot',0,18),(104,'Jesus of Suburbia','2004-09-21','Punk Rock','00:09:08','https://www.youtube.com/results?search_query=Green+Day+Jesus+of+Suburbia',0,18),(105,'Holiday','2004-09-21','Punk Rock','00:03:52','https://www.youtube.com/results?search_query=Green+Day+Holiday',0,18),(106,'Boulevard of Broken Dreams','2004-09-21','Alternative Rock','00:04:20','https://www.youtube.com/results?search_query=Green+Day+Boulevard+of+Broken+Dreams',0,18),(107,'Are We the Waiting','2004-09-21','Punk Rock','00:02:42','https://www.youtube.com/results?search_query=Green+Day+Are+We+the+Waiting',0,18),(108,'St Jimmy','2004-09-21','Punk Rock','00:02:55','https://www.youtube.com/results?search_query=Green+Day+St+Jimmy',0,18),(109,'Papercut','2000-10-24','Nu Metal','00:03:05','https://www.youtube.com/results?search_query=Linkin+Park+Papercut',0,19),(110,'One Step Closer','2000-10-24','Nu Metal','00:02:36','https://www.youtube.com/results?search_query=Linkin+Park+One+Step+Closer',0,19),(111,'With You','2000-10-24','Nu Metal','00:03:23','https://www.youtube.com/results?search_query=Linkin+Park+With+You',0,19),(112,'Points of Authority','2000-10-24','Nu Metal','00:03:20','https://www.youtube.com/results?search_query=Linkin+Park+Points+of+Authority',0,19),(113,'Crawling','2000-10-24','Nu Metal','00:03:29','https://www.youtube.com/results?search_query=Linkin+Park+Crawling',0,19),(114,'Runaway','2000-10-24','Nu Metal','00:03:03','https://www.youtube.com/results?search_query=Linkin+Park+Runaway',0,19),(115,'Doll','1997-05-20','Alternative Rock','00:01:23','https://www.youtube.com/results?search_query=Foo+Fighters+Doll',0,20),(116,'Monkey Wrench','1997-05-20','Alternative Rock','00:03:51','https://www.youtube.com/results?search_query=Foo+Fighters+Monkey+Wrench',0,20),(117,'Hey Johnny Park','1997-05-20','Alternative Rock','00:04:08','https://www.youtube.com/results?search_query=Foo+Fighters+Hey+Johnny+Park',0,20),(118,'My Poor Brain','1997-05-20','Alternative Rock','00:03:33','https://www.youtube.com/results?search_query=Foo+Fighters+My+Poor+Brain',0,20),(119,'Wind Up','1997-05-20','Alternative Rock','00:02:32','https://www.youtube.com/results?search_query=Foo+Fighters+Wind+Up',0,20),(120,'Up in Arms','1997-05-20','Alternative Rock','00:02:15','https://www.youtube.com/results?search_query=Foo+Fighters+Up+in+Arms',0,20),(121,'Five Years','1972-06-16','Glam Rock','00:04:42','https://www.youtube.com/results?search_query=David+Bowie+Five+Years',0,21),(122,'Soul Love','1972-06-16','Glam Rock','00:03:33','https://www.youtube.com/results?search_query=David+Bowie+Soul+Love',0,21),(123,'Moonage Daydream','1972-06-16','Glam Rock','00:04:40','https://www.youtube.com/results?search_query=David+Bowie+Moonage+Daydream',0,21),(124,'Starman','1972-06-16','Glam Rock','00:04:16','https://www.youtube.com/results?search_query=David+Bowie+Starman',0,21),(125,'It Aint Easy','1972-06-16','Glam Rock','00:02:58','https://www.youtube.com/results?search_query=David+Bowie+It+Aint+Easy',0,21),(126,'Lady Stardust','1972-06-16','Glam Rock','00:03:20','https://www.youtube.com/results?search_query=David+Bowie+Lady+Stardust',0,21),(127,'Pray You Catch Me','2016-04-23','R&B','00:03:16','https://www.youtube.com/results?search_query=Beyonce+Pray+You+Catch+Me',0,22),(128,'Hold Up','2016-04-23','R&B','00:03:41','https://www.youtube.com/results?search_query=Beyonce+Hold+Up',0,22),(129,'Dont Hurt Yourself','2016-04-23','Rock','00:03:53','https://www.youtube.com/results?search_query=Beyonce+Dont+Hurt+Yourself',0,22),(130,'Sorry','2016-04-23','R&B','00:03:52','https://www.youtube.com/results?search_query=Beyonce+Sorry',0,22),(131,'6 Inch','2016-04-23','R&B','00:04:20','https://www.youtube.com/results?search_query=Beyonce+6+Inch',0,22),(132,'Daddy Lessons','2016-04-23','Country Pop','00:04:48','https://www.youtube.com/results?search_query=Beyonce+Daddy+Lessons',0,22),(133,'Golden','2019-12-13','Pop Rock','00:03:28','https://www.youtube.com/results?search_query=Harry+Styles+Golden',0,23),(134,'Watermelon Sugar','2019-12-13','Pop Rock','00:02:54','https://www.youtube.com/results?search_query=Harry+Styles+Watermelon+Sugar',0,23),(135,'Adore You','2019-12-13','Pop','00:03:27','https://www.youtube.com/results?search_query=Harry+Styles+Adore+You',0,23),(136,'Lights Up','2019-12-13','Pop','00:02:52','https://www.youtube.com/results?search_query=Harry+Styles+Lights+Up',0,23),(137,'Cherry','2019-12-13','Indie Pop','00:04:19','https://www.youtube.com/results?search_query=Harry+Styles+Cherry',0,23),(138,'Falling','2019-12-13','Pop','00:04:00','https://www.youtube.com/results?search_query=Harry+Styles+Falling',0,23),(139,'WTF Do I Know','2020-11-27','Rock','00:02:22','https://www.youtube.com/results?search_query=Miley+Cyrus+WTF+Do+I+Know',0,24),(140,'Plastic Hearts','2020-11-27','Rock','00:03:25','https://www.youtube.com/results?search_query=Miley+Cyrus+Plastic+Hearts',0,24),(141,'Angels Like You','2020-11-27','Pop Rock','00:03:16','https://www.youtube.com/results?search_query=Miley+Cyrus+Angels+Like+You',0,24),(142,'Prisoner','2020-11-27','Pop Rock','00:02:49','https://www.youtube.com/results?search_query=Miley+Cyrus+Prisoner',0,24),(143,'Gimme What I Want','2020-11-27','Rock','00:02:53','https://www.youtube.com/results?search_query=Miley+Cyrus+Gimme+What+I+Want',0,24),(144,'Midnight Sky','2020-11-27','Pop Rock','00:03:43','https://www.youtube.com/results?search_query=Miley+Cyrus+Midnight+Sky',0,24),(145,'What You Waiting For','2004-11-23','Dance Pop','00:03:41','https://www.youtube.com/results?search_query=Gwen+Stefani+What+You+Waiting+For',0,25),(146,'Rich Girl','2004-11-23','Dance Pop','00:03:56','https://www.youtube.com/results?search_query=Gwen+Stefani+Rich+Girl',0,25),(147,'Hollaback Girl','2004-11-23','Dance Pop','00:03:20','https://www.youtube.com/results?search_query=Gwen+Stefani+Hollaback+Girl',0,25),(148,'Cool','2004-11-23','Pop','00:03:09','https://www.youtube.com/results?search_query=Gwen+Stefani+Cool',0,25),(149,'Bubble Pop Electric','2004-11-23','Electropop','00:03:42','https://www.youtube.com/results?search_query=Gwen+Stefani+Bubble+Pop+Electric',0,25),(150,'Luxurious','2004-11-23','R&B','00:04:24','https://www.youtube.com/results?search_query=Gwen+Stefani+Luxurious',0,25);
/*!40000 ALTER TABLE `song` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `song_written_by`
--

DROP TABLE IF EXISTS `song_written_by`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `song_written_by` (
  `song_id` int unsigned NOT NULL,
  `writer_id` int unsigned NOT NULL,
  PRIMARY KEY (`song_id`,`writer_id`),
  KEY `Written_By_ID_idx` (`writer_id`),
  CONSTRAINT `Song_Written_ID` FOREIGN KEY (`song_id`) REFERENCES `song` (`song_id`),
  CONSTRAINT `Written_By_ID` FOREIGN KEY (`writer_id`) REFERENCES `writer` (`writer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `song_written_by`
--

LOCK TABLES `song_written_by` WRITE;
/*!40000 ALTER TABLE `song_written_by` DISABLE KEYS */;
INSERT INTO `song_written_by` VALUES (1,1),(2,1),(3,1),(4,1),(5,1),(6,1),(2,2),(3,2),(5,2),(2,3),(3,3),(5,3),(7,4),(8,4),(9,4),(10,4),(11,4),(12,4),(133,4),(134,4),(135,4),(136,4),(137,4),(138,4),(7,5),(11,5),(12,5),(133,5),(134,5),(135,5),(136,5),(137,5),(138,5),(9,6),(10,6),(13,7),(14,7),(15,7),(16,7),(17,7),(18,7),(13,8),(14,8),(15,8),(16,8),(17,8),(18,8),(13,9),(16,9),(17,9),(19,10),(20,10),(21,10),(22,10),(23,10),(24,10),(19,11),(20,11),(23,11),(21,12),(24,12),(1,13),(19,13),(25,14),(26,14),(27,14),(28,14),(29,14),(30,14),(25,16),(26,16),(27,16),(28,16),(29,16),(30,16),(31,17),(32,17),(33,17),(34,17),(35,17),(36,17),(127,17),(128,17),(129,17),(130,17),(131,17),(132,17),(139,17),(140,17),(141,17),(142,17),(143,17),(144,17),(31,18),(32,18),(33,18),(34,18),(35,18),(36,18),(127,18),(128,18),(129,18),(130,18),(131,18),(132,18),(139,18),(140,18),(141,18),(142,18),(143,18),(144,18),(37,19),(38,19),(39,19),(40,19),(41,19),(42,19),(37,20),(38,20),(39,20),(40,20),(41,20),(42,20),(37,21),(43,22),(44,22),(45,22),(46,22),(47,22),(48,22),(43,23),(44,23),(45,23),(46,23),(47,23),(48,23),(49,24),(50,24),(51,24),(52,24),(53,24),(54,24),(56,24),(51,25),(55,25),(55,26),(57,27),(58,27),(59,27),(60,27),(61,27),(62,27),(57,28),(58,28),(59,28),(60,28),(61,28),(62,28),(63,29),(64,29),(65,29),(66,29),(63,30),(64,30),(65,30),(66,30),(67,31),(68,31),(69,31),(70,31),(71,31),(72,31),(107,31),(108,31),(109,31),(110,31),(111,31),(112,31),(113,31),(114,31),(67,32),(68,32),(69,32),(70,32),(71,32),(72,32),(107,32),(108,32),(109,32),(110,32),(111,32),(112,32),(113,32),(114,32),(73,35),(74,35),(75,35),(76,35),(77,35),(78,35),(115,35),(116,35),(117,35),(118,35),(119,35),(120,35),(121,35),(122,35),(123,35),(124,35),(125,35),(126,35),(79,36),(80,36),(81,36),(82,36),(83,36),(84,36),(115,36),(116,36),(117,36),(118,36),(119,36),(120,36),(121,36),(122,36),(123,36),(124,36),(125,36),(126,36),(79,37),(80,37),(81,37),(82,37),(83,37),(84,37),(85,39),(86,39),(87,39),(88,39),(89,39),(90,39),(145,39),(146,39),(147,39),(148,39),(149,39),(150,39),(85,40),(86,40),(87,40),(88,40),(89,40),(90,40),(145,40),(146,40),(147,40),(148,40),(149,40),(150,40),(85,41),(86,41),(87,41),(88,41),(89,41),(90,41),(85,42),(86,42),(87,42),(88,42),(89,42),(90,42),(91,43),(92,43),(93,43),(94,43),(95,43),(96,43),(91,44),(92,44),(93,44),(94,44),(95,44),(96,44),(91,45),(97,47),(98,47),(99,47),(100,47),(101,47),(102,47),(103,47),(104,47),(105,47),(106,47),(97,48),(98,48),(100,48),(101,48),(102,48),(103,48),(104,48),(105,48),(106,48),(99,49);
/*!40000 ALTER TABLE `song_written_by` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `stream`
--

DROP TABLE IF EXISTS `stream`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `stream` (
  `stream_id` int unsigned NOT NULL AUTO_INCREMENT,
  `user_id` int unsigned NOT NULL,
  `song_id` int unsigned NOT NULL,
  `time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`stream_id`),
  KEY `Stream_User_idx` (`user_id`),
  KEY `Stream_Song_idx` (`song_id`),
  CONSTRAINT `Stream_Song` FOREIGN KEY (`song_id`) REFERENCES `song` (`song_id`),
  CONSTRAINT `Stream_User` FOREIGN KEY (`user_id`) REFERENCES `member` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `stream`
--

LOCK TABLES `stream` WRITE;
/*!40000 ALTER TABLE `stream` DISABLE KEYS */;
/*!40000 ALTER TABLE `stream` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `subscription`
--

DROP TABLE IF EXISTS `subscription`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `subscription` (
  `name` varchar(45) NOT NULL,
  `logins` tinyint(1) unsigned zerofill NOT NULL,
  PRIMARY KEY (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `subscription`
--

LOCK TABLES `subscription` WRITE;
/*!40000 ALTER TABLE `subscription` DISABLE KEYS */;
INSERT INTO `subscription` VALUES ('Single',1),('Triple',3);
/*!40000 ALTER TABLE `subscription` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `user_id` int unsigned NOT NULL AUTO_INCREMENT,
  `email` varchar(45) NOT NULL,
  `name` varchar(45) NOT NULL,
  `address` varchar(45) NOT NULL,
  `phone#` bigint DEFAULT NULL,
  `username` varchar(45) NOT NULL,
  `password` varchar(45) NOT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin@example.com','admin','12 Falcon Lane',1234567890,'admin','admin'),(2,'james.miller@example.com','James Miller','124 Oak Street',3045550101,'jmiller','jmiller'),(3,'sarah.johnson@example.com','Sarah Johnson','52 Pine Avenue',3045550102,'sjohnson','sjohnson'),(4,'michael.brown@example.com','Michael Brown','831 Maple Road',3045550103,'mbrown','mbrown'),(5,'emily.davis@example.com','Emily Davis','19 Cedar Lane',3045550104,'edavis','edavis'),(6,'robert.wilson@example.com','Robert Wilson','442 Birch Drive',3045550105,'rwilson','rwilson'),(7,'olivia.moore@example.com','Olivia Moore','76 Elm Street',3045550106,'omoore','omoore'),(8,'william.taylor@example.com','William Taylor','203 Walnut Avenue',3045550107,'wtaylor','wtaylor'),(9,'ava.anderson@example.com','Ava Anderson','915 Cherry Road',3045550108,'aanderson','aanderson'),(10,'david.thomas@example.com','David Thomas','38 Spruce Lane',3045550109,'dthomas','dthomas'),(11,'sophia.jackson@example.com','Sophia Jackson','601 Willow Drive',3045550110,'sjackson','sjackson'),(12,'daniel.white@example.com','Daniel White','87 Aspen Street',3045550111,'dwhite','dwhite'),(13,'isabella.harris@example.com','Isabella Harris','321 Poplar Avenue',3045550112,'iharris','iharris'),(14,'matthew.martin@example.com','Matthew Martin','44 Magnolia Road',3045550113,'mmartin','mmartin'),(15,'mia.thompson@example.com','Mia Thompson','712 Cypress Lane',3045550114,'mthompson','mthompson'),(16,'joseph.garcia@example.com','Joseph Garcia','156 Redwood Drive',3045550115,'jgarcia','jgarcia'),(17,'charlotte.martinez@example.com','Charlotte Martinez','29 Dogwood Street',3045550116,'cmartinez','cmartinez'),(18,'andrew.robinson@example.com','Andrew Robinson','843 Sycamore Avenue',3045550117,'arobinson','arobinson'),(19,'amelia.clark@example.com','Amelia Clark','67 Chestnut Road',3045550118,'aclark','aclark'),(20,'christopher.lewis@example.com','Christopher Lewis','502 Ash Lane',3045550119,'clewis','clewis'),(21,'harper.walker@example.com','Harper Walker','118 Holly Drive',3045550120,'hwalker','hwalker');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `writer`
--

DROP TABLE IF EXISTS `writer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `writer` (
  `writer_id` int unsigned NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  PRIMARY KEY (`writer_id`)
) ENGINE=InnoDB AUTO_INCREMENT=51 DEFAULT CHARSET=utf8mb3;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `writer`
--

LOCK TABLES `writer` WRITE;
/*!40000 ALTER TABLE `writer` DISABLE KEYS */;
INSERT INTO `writer` VALUES (1,'Taylor Swift'),(2,'Max Martin'),(3,'Shellback'),(4,'Ed Sheeran'),(5,'Johnny McDaid'),(6,'Steve Mac'),(7,'Bruno Mars'),(8,'Philip Lawrence'),(9,'Christopher Brody Brown'),(10,'Adele'),(11,'Paul Epworth'),(12,'Dan Wilson'),(13,'Ryan Tedder'),(14,'The Weeknd'),(15,'Max Martin'),(16,'Oscar Holter'),(17,'Billie Eilish'),(18,'Finneas OConnell'),(19,'Post Malone'),(20,'Louis Bell'),(21,'Billy Walsh'),(22,'Kendrick Lamar'),(23,'Mike Will Made It'),(24,'Dolly Parton'),(25,'Elton John'),(26,'Bernie Taupin'),(27,'John Lennon'),(28,'Paul McCartney'),(29,'George Harrison'),(30,'Ringo Starr'),(31,'Freddie Mercury'),(32,'Brian May'),(33,'Roger Taylor'),(34,'John Deacon'),(35,'Kurt Cobain'),(36,'Stevie Nicks'),(37,'Lindsey Buckingham'),(38,'Christine McVie'),(39,'Chris Martin'),(40,'Jonny Buckland'),(41,'Guy Berryman'),(42,'Will Champion'),(43,'Dan Reynolds'),(44,'Wayne Sermon'),(45,'Ben McKee'),(46,'Daniel Platzman'),(47,'Adam Levine'),(48,'Jesse Carmichael'),(49,'James Valentine'),(50,'Mickey Madden');
/*!40000 ALTER TABLE `writer` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-11-03 15:22:39
