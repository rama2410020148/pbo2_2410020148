-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 18, 2026 at 04:36 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `uaspbo`
--

-- --------------------------------------------------------

--
-- Table structure for table `buku`
--

CREATE TABLE `buku` (
  `id_buku` varchar(10) NOT NULL,
  `judul_buku` varchar(150) DEFAULT NULL,
  `pengarang` varchar(100) DEFAULT NULL,
  `penerbit` varchar(100) DEFAULT NULL,
  `tahun_terbit` int(4) DEFAULT NULL,
  `stok` int(11) DEFAULT NULL,
  `harga` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `buku`
--

INSERT INTO `buku` (`id_buku`, `judul_buku`, `pengarang`, `penerbit`, `tahun_terbit`, `stok`, `harga`) VALUES
('B001', 'Harry Potter And The Sorcerers Stone', 'J.K. Rowling', 'Bloomsburry', 1997, 25, 50000),
('B002', 'Harry Potter and The Chamber of Secrets', 'J.K. Rowling', 'Bloomsburry', 1998, 20, 55000),
('B003', 'Harry Potter and the Prisoner of Azkaban', 'J.K. Rowling', 'Bloomsbury', 1999, 15, 150000),
('B004', 'Harry Potter and the Goblet of Fire', 'J.K. Rowling', 'Bloomsbury', 2000, 27, 175000),
('B005', 'Harry Potter and the Order of the Phoenix', 'J.K. Rowling', 'Bloomsbury', 2003, 19, 180000),
('B006', 'Harry Potter and the Half-Blood Prince', 'J.K. Rowling', 'Bloomsbury', 2005, 7, 170000),
('B007', 'Harry Potter and the Deathly Hallows', 'J.K. Rowling', 'Bloomsbury', 2007, 30, 190000),
('B008', 'It Ends With Us', 'Colleen Hoover', 'Atria Books', 2016, 30, 145000),
('B009', 'It Starts With Us', 'Colleen Hoover', 'Atria Books', 2022, 28, 155000),
('B010', 'The Midnight Library', 'Matt Haig', 'Canongate', 2020, 25, 165000),
('B011', 'Atomic Habits', 'James Clear', 'Penguin Random House', 2018, 40, 135000),
('B012', 'The Silent Patient', 'Alex Michaelides', 'Celadon Books', 2019, 22, 175000),
('B013', 'Verity', 'Colleen Hoover', 'Grand Central Publishing', 2018, 27, 160000),
('B014', 'A Court of Thorns and Roses', 'Sarah J. Maas', 'Bloomsbury', 2015, 18, 180000),
('B015', 'A Court of Mist and Fury', 'Sarah J. Maas', 'Bloomsbury', 2016, 16, 185000),
('B016', 'The Alchemist', 'Paulo Coelho', 'HarperCollins', 1988, 35, 120000),
('B017', 'Fourth Wing', 'Rebecca Yarros', 'Red Tower Books', 2023, 20, 195000),
('B018', 'The Housemaid', 'Freida McFadden', 'Bookouture', 2022, 26, 155000),
('B019', 'Ugly Love', 'Colleen Hoover', 'Atria Books', 2014, 29, 140000),
('B020', 'The Seven Husbands of Evelyn Hugo', 'Taylor Jenkins Reid', 'Atria Books', 2017, 24, 165000),
('B021', 'Before the Coffee Gets Cold', 'Toshikazu Kawaguchi', 'Picador', 2019, 20, 150000),
('B022', 'Tomorrow, and Tomorrow, and Tomorrow', 'Gabrielle Zevin', 'Knopf', 2022, 18, 175000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `buku`
--
ALTER TABLE `buku`
  ADD PRIMARY KEY (`id_buku`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
