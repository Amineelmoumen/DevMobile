-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : lun. 05 jan. 2026 à 13:19
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `emploi_publiqueapp`
--

-- --------------------------------------------------------

--
-- Structure de la table `cache`
--

CREATE TABLE `cache` (
  `key` varchar(255) NOT NULL,
  `value` mediumtext NOT NULL,
  `expiration` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `cache_locks`
--

CREATE TABLE `cache_locks` (
  `key` varchar(255) NOT NULL,
  `owner` varchar(255) NOT NULL,
  `expiration` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `candidatures`
--

CREATE TABLE `candidatures` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `user_id` bigint(20) UNSIGNED NOT NULL,
  `offre_id` bigint(20) UNSIGNED NOT NULL,
  `cv_file_id` bigint(20) UNSIGNED NOT NULL,
  `status` varchar(255) NOT NULL DEFAULT 'en_attente',
  `message` text DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `candidatures`
--

INSERT INTO `candidatures` (`id`, `user_id`, `offre_id`, `cv_file_id`, `status`, `message`, `created_at`, `updated_at`) VALUES
(1, 2, 1, 7, 'en_attente', NULL, '2025-12-17 00:53:30', '2025-12-17 00:53:30'),
(2, 2, 2, 7, 'en_attente', 'testest', '2025-12-17 00:55:23', '2025-12-17 00:55:23');

-- --------------------------------------------------------

--
-- Structure de la table `cv_files`
--

CREATE TABLE `cv_files` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `user_id` bigint(20) UNSIGNED NOT NULL,
  `file_path` varchar(255) NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `cv_files`
--

INSERT INTO `cv_files` (`id`, `user_id`, `file_path`, `created_at`, `updated_at`) VALUES
(1, 1, 'cvs/g6pTfh2URu46MRIMkwD3bkKQI8zfKDOb6cD8IUZC.pdf', '2025-12-14 18:37:42', '2025-12-14 18:37:42'),
(2, 1, 'cvs/nrIv9GoIpKA2b3Vxz4G6wrqbrZRQ8ihu5OesgQuR.pdf', '2025-12-16 15:25:50', '2025-12-16 15:25:50'),
(3, 3, 'cvs/8tWr0lYRi9vHyUXwhiVEqamrjpBEWJCBUauMODuS.pdf', '2025-12-16 15:38:09', '2025-12-16 15:38:09'),
(4, 3, 'cvs/ckmGRAsgA8jFiPxFJ0mXuRvQsMAImEABEEexFUMo.pdf', '2025-12-16 16:06:59', '2025-12-16 16:06:59'),
(5, 2, 'cvs/r9FVgvIjSNufjbJ6ZJN7Z3j2elj1SFx6Es45Iju0.pdf', '2025-12-16 16:21:19', '2025-12-16 16:21:19'),
(6, 2, 'cvs/bgT8dNHZUkoTwVVE6R3V8etMVOCFbJu6GQeBE9Eu.pdf', '2025-12-16 16:21:58', '2025-12-16 16:21:58'),
(7, 2, 'cvs/DdhBw8SpqjfhsOgtd8yTPnGcLtm8HeyoeRTQS55U.pdf', '2025-12-16 16:22:23', '2025-12-16 16:22:23'),
(8, 2, 'cvs/EkYakmxiBLoulougCimRKC0W8p1UVhbBgK5sgEtk.pdf', '2025-12-16 16:22:34', '2025-12-16 16:22:34'),
(9, 2, 'cvs/3n4TeoDjdZ2BLNwU5Y7Nou3f1AewgVoeoIbF9bVM.pdf', '2025-12-16 17:16:04', '2025-12-16 17:16:04'),
(10, 2, 'cvs/w51TBGfnfzxW3dzB4TmElotr0H3Y9VqmhF7yPVCW.pdf', '2025-12-16 17:16:23', '2025-12-16 17:16:23'),
(11, 2, 'cvs/5ExxTKPaUe1B5QkwkqPCD5KXUqLlNJuz1xyzGxSN.pdf', '2025-12-16 17:16:29', '2025-12-16 17:16:29'),
(12, 2, 'cvs/8BlFnnLO4xVdJx4kIu7mVt5bupzaeRe6NxOE2fgT.pdf', '2025-12-16 17:16:31', '2025-12-16 17:16:31'),
(13, 2, 'cvs/mc2meReUogT0FIgCx0T5ZrCXgua6WeiXA2vgpgyy.pdf', '2025-12-16 17:17:34', '2025-12-16 17:17:34'),
(14, 2, 'cvs/nDHh87WMMFLjBdVDM7XZpsV51d58i70AWY2SHjeA.pdf', '2025-12-16 17:30:52', '2025-12-16 17:30:52'),
(16, 2, 'cvs/ZmY8coN5b6qRz7uBpD0kI1usLOASb9YATMlRyJ1p.pdf', '2025-12-16 17:50:26', '2025-12-16 17:50:26'),
(17, 2, 'cvs/zDSvfTiOYoVNTtdRBYFICdKUblDLltRp4V5to3PT.pdf', '2025-12-16 18:30:10', '2025-12-16 18:30:10'),
(19, 2, 'cvs/IcDyBdf6PK0vUgrLA6jFJQKx55eAjli69a6kb98Z.pdf', '2025-12-16 18:33:45', '2025-12-16 18:33:45'),
(21, 2, 'cvs/aTRuISdBt0Il8S6DedgzYj2EgL4eIZXrxcdbQC2Z.pdf', '2025-12-16 18:33:51', '2025-12-16 18:33:51'),
(23, 2, 'cvs/IiDb9uGF7mlSee48qJtTzEqefAAkjt2ed8r1U3wh.pdf', '2025-12-16 18:33:54', '2025-12-16 18:33:54'),
(27, 2, 'cvs/xDMnXjZrwtc62ul9rzIrapg1BCmLH23RXsYPXIKz.pdf', '2025-12-16 18:39:33', '2025-12-16 18:39:33'),
(28, 2, 'cvs/N4QEhvBDqFdFv2CFwMruiA08JV0KWuTlu49mUGLN.pdf', '2025-12-16 18:39:34', '2025-12-16 18:39:34'),
(29, 2, 'cvs/EJFyYnuiDQJweXXt4vZLPNuggWG5XTofEihO7SQC.pdf', '2025-12-16 18:40:48', '2025-12-16 18:40:48'),
(30, 1, 'cvs/hkhyqZtocIjVzc2P6lMJJ6PAYHjyngUHNCb8gAA5.pdf', '2025-12-16 18:58:20', '2025-12-16 18:58:20'),
(31, 1, 'cvs/0RbrBHVpGk9baDT9G4HBFVVrsXCtyClTUiUlKlmN.pdf', '2025-12-16 18:59:07', '2025-12-16 18:59:07'),
(32, 1, 'cvs/QFenZiLhjjIen58JUuvGQnsMaKJ2XLXqjh3IiFuF.pdf', '2025-12-16 19:05:38', '2025-12-16 19:05:38'),
(33, 1, 'cvs/rY2qARfDGLpUrWOHUPSZsqodytC2jTZNxpNUPLha.pdf', '2025-12-16 19:17:52', '2025-12-16 19:17:52'),
(35, 2, 'cvs/p5oxJfW8h0qZlC37yDwhP6EsFJfSDd9fPyS9ZzVr.pdf', '2025-12-16 20:22:47', '2025-12-16 20:22:47');

-- --------------------------------------------------------

--
-- Structure de la table `failed_jobs`
--

CREATE TABLE `failed_jobs` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `uuid` varchar(255) NOT NULL,
  `connection` text NOT NULL,
  `queue` text NOT NULL,
  `payload` longtext NOT NULL,
  `exception` longtext NOT NULL,
  `failed_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `favorites`
--

CREATE TABLE `favorites` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `user_id` bigint(20) UNSIGNED NOT NULL,
  `offre_id` bigint(20) UNSIGNED NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `favorites`
--

INSERT INTO `favorites` (`id`, `user_id`, `offre_id`, `created_at`, `updated_at`) VALUES
(1, 1, 1, '2025-12-14 20:44:09', '2025-12-14 20:44:09'),
(2, 1, 3, '2025-12-16 13:52:20', '2025-12-16 13:52:20');

-- --------------------------------------------------------

--
-- Structure de la table `jobs`
--

CREATE TABLE `jobs` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `queue` varchar(255) NOT NULL,
  `payload` longtext NOT NULL,
  `attempts` tinyint(3) UNSIGNED NOT NULL,
  `reserved_at` int(10) UNSIGNED DEFAULT NULL,
  `available_at` int(10) UNSIGNED NOT NULL,
  `created_at` int(10) UNSIGNED NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `job_batches`
--

CREATE TABLE `job_batches` (
  `id` varchar(255) NOT NULL,
  `name` varchar(255) NOT NULL,
  `total_jobs` int(11) NOT NULL,
  `pending_jobs` int(11) NOT NULL,
  `failed_jobs` int(11) NOT NULL,
  `failed_job_ids` longtext NOT NULL,
  `options` mediumtext DEFAULT NULL,
  `cancelled_at` int(11) DEFAULT NULL,
  `created_at` int(11) NOT NULL,
  `finished_at` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Structure de la table `migrations`
--

CREATE TABLE `migrations` (
  `id` int(10) UNSIGNED NOT NULL,
  `migration` varchar(255) NOT NULL,
  `batch` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `migrations`
--

INSERT INTO `migrations` (`id`, `migration`, `batch`) VALUES
(1, '0001_01_01_000000_create_users_table', 1),
(2, '0001_01_01_000001_create_cache_table', 1),
(3, '0001_01_01_000002_create_jobs_table', 1),
(4, '2025_12_14_002003_create_offres_table', 1),
(5, '2025_12_14_002736_create_favorites_table', 1),
(6, '2025_12_14_003104_create_notifications_table', 1),
(7, '2025_12_14_003147_create_cv_files_table', 1),
(8, '2025_12_14_004407_candidature', 1),
(9, '2025_12_14_005051_create_personal_access_tokens_table', 1);

-- --------------------------------------------------------

--
-- Structure de la table `notifications`
--

CREATE TABLE `notifications` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `user_id` bigint(20) UNSIGNED NOT NULL,
  `title` varchar(255) NOT NULL,
  `message` text NOT NULL,
  `is_read` tinyint(1) NOT NULL DEFAULT 0,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `notifications`
--

INSERT INTO `notifications` (`id`, `user_id`, `title`, `message`, `is_read`, `created_at`, `updated_at`) VALUES
(1, 1, 'Nouvelle offre disponible', 'Une nouvelle offre correspondant à votre profil est disponible.', 1, '2025-12-16 14:05:03', '2025-12-16 13:53:14'),
(2, 2, 'Mise à jour de profil', 'Votre profil a été mis à jour avec succès.', 1, '2025-12-16 14:05:03', '2025-12-16 14:05:03'),
(3, 1, 'Offre expirée', 'L\'offre pour laquelle vous avez postulé a expiré.', 1, '2025-12-16 14:05:03', '2025-12-16 13:35:33'),
(4, 3, 'Nouvelle candidature reçue', 'Vous avez reçu une nouvelle candidature pour l\'offre \"Développeur Web\".', 0, '2025-12-16 14:05:03', '2025-12-16 14:05:03');

-- --------------------------------------------------------

--
-- Structure de la table `offres`
--

CREATE TABLE `offres` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `title` varchar(255) NOT NULL,
  `description` text NOT NULL,
  `company` varchar(255) NOT NULL,
  `city` varchar(255) NOT NULL,
  `salary` varchar(255) DEFAULT NULL,
  `deadline` date NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `offres`
--

INSERT INTO `offres` (`id`, `title`, `description`, `company`, `city`, `salary`, `deadline`, `created_at`, `updated_at`) VALUES
(1, 'Développeur Laravel', 'Maîtrise Laravel, API REST et MySQL', 'WebCorp', 'Rabat', '8000 DH', '2025-04-15', NULL, NULL),
(2, 'Designer UI/UX', 'Création de maquettes et expériences utilisateurs', 'DesignPro', 'Marrakech', '7000 DH', '2025-04-10', NULL, NULL),
(3, 'Stage Développement Web', 'Stage pour étudiants en informatique', 'StartUpLab', 'Fès', NULL, '2025-05-01', NULL, NULL);

-- --------------------------------------------------------

--
-- Structure de la table `personal_access_tokens`
--

CREATE TABLE `personal_access_tokens` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `tokenable_type` varchar(255) NOT NULL,
  `tokenable_id` bigint(20) UNSIGNED NOT NULL,
  `name` text NOT NULL,
  `token` varchar(64) NOT NULL,
  `abilities` text DEFAULT NULL,
  `last_used_at` timestamp NULL DEFAULT NULL,
  `expires_at` timestamp NULL DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `personal_access_tokens`
--

INSERT INTO `personal_access_tokens` (`id`, `tokenable_type`, `tokenable_id`, `name`, `token`, `abilities`, `last_used_at`, `expires_at`, `created_at`, `updated_at`) VALUES
(1, 'App\\Models\\User', 1, 'api_token', '04ca4e0bb049338ebd47f25c65b93a88131141cc1ec15c7e966839d47e3fd848', '[\"*\"]', NULL, NULL, '2025-12-14 01:15:52', '2025-12-14 01:15:52'),
(2, 'App\\Models\\User', 2, 'api_token', '1f381a89a70f5ae949ad124c3fbae8f403354734b30991c5ccd5c92219a53879', '[\"*\"]', NULL, NULL, '2025-12-14 12:30:15', '2025-12-14 12:30:15'),
(3, 'App\\Models\\User', 3, 'api_token', '683eeadb6c38957b717250cfb8e338f5ab962f876c5ca2512c3ac400a771f078', '[\"*\"]', NULL, NULL, '2025-12-14 12:41:02', '2025-12-14 12:41:02'),
(4, 'App\\Models\\User', 1, 'api_token', '1c96a08b380cef370169a7588661e28b2ccc6ab06fa447503e632b34a963d526', '[\"*\"]', NULL, NULL, '2025-12-14 13:03:53', '2025-12-14 13:03:53'),
(5, 'App\\Models\\User', 1, 'api_token', '54e2e0243b3e6e449cba9dce074793619b604db92fda8e14ae3f24d288603005', '[\"*\"]', NULL, NULL, '2025-12-14 14:23:30', '2025-12-14 14:23:30'),
(6, 'App\\Models\\User', 1, 'api_token', 'c5e60b22c760b3d7003879eb9e9fcea67aa7fde8ff8cda2081e42d2c6e0976db', '[\"*\"]', NULL, NULL, '2025-12-14 14:23:30', '2025-12-14 14:23:30'),
(7, 'App\\Models\\User', 1, 'api_token', '9e8e1994ee752aeb4d37d6e54e626a9ca0360d6077aaaec13e9a2ac160eee244', '[\"*\"]', NULL, NULL, '2025-12-14 14:28:10', '2025-12-14 14:28:10'),
(8, 'App\\Models\\User', 1, 'api_token', '6315b976f71a2aa26e80662ac2413b3369f898f647de07543ae8fa66e99c4892', '[\"*\"]', NULL, NULL, '2025-12-14 14:58:22', '2025-12-14 14:58:22'),
(9, 'App\\Models\\User', 1, 'api_token', '443010bad2c11fd8ec572c9df0af5b707faf9e42d12f04f073c0b55e15919c35', '[\"*\"]', NULL, NULL, '2025-12-14 16:00:35', '2025-12-14 16:00:35'),
(10, 'App\\Models\\User', 1, 'api_token', 'cbc8c2dba9a93a51c4cf8eb8c402db61db08077f96037bfd1ca2089c17632113', '[\"*\"]', NULL, NULL, '2025-12-14 16:03:45', '2025-12-14 16:03:45'),
(11, 'App\\Models\\User', 1, 'api_token', 'dfe3255e8d2bb1052dc4969aeb7fb39ddab2a44b6bfee5a4961b81f704bd5a49', '[\"*\"]', NULL, NULL, '2025-12-14 16:11:50', '2025-12-14 16:11:50'),
(12, 'App\\Models\\User', 1, 'api_token', '7ae51654b1643fac972dd8441d19a1050eba0029c568c89a323bbacc43f2d6b7', '[\"*\"]', NULL, NULL, '2025-12-14 16:20:35', '2025-12-14 16:20:35'),
(13, 'App\\Models\\User', 1, 'api_token', '9bc2e245a1c94e64988c3cb21f8b8f7ea0d4c36b7271dc3bfd31732180a5dc5c', '[\"*\"]', NULL, NULL, '2025-12-14 16:24:53', '2025-12-14 16:24:53'),
(14, 'App\\Models\\User', 1, 'api_token', '16e63d52c696cfb455a171cd2093cd9e879c15db6c8004283d5d6bf54cbe3aab', '[\"*\"]', NULL, NULL, '2025-12-14 16:27:15', '2025-12-14 16:27:15'),
(15, 'App\\Models\\User', 1, 'api_token', 'c732883d2b9bf7b17a1111515b051b4e28e17fa542483800bc6a43ad1a923aa3', '[\"*\"]', NULL, NULL, '2025-12-14 16:32:03', '2025-12-14 16:32:03'),
(16, 'App\\Models\\User', 1, 'api_token', 'bd3dc61257a8e79dd2f81d9d7e38b05ae6a737c208773d24fef77aec5c23b688', '[\"*\"]', NULL, NULL, '2025-12-14 16:46:46', '2025-12-14 16:46:46'),
(17, 'App\\Models\\User', 1, 'api_token', 'd817d95652df842ac738cc8f02d60fea5729fd47e71da35316acf67458ca23c3', '[\"*\"]', NULL, NULL, '2025-12-14 17:01:32', '2025-12-14 17:01:32'),
(18, 'App\\Models\\User', 1, 'api_token', 'fcf8d49cc971ce8573ec234a805d52ffc3eb5c75c64c42bb4fb264b20cb60657', '[\"*\"]', NULL, NULL, '2025-12-14 17:15:57', '2025-12-14 17:15:57'),
(19, 'App\\Models\\User', 1, 'api_token', '67b3da05e3b960f5cf9abb4b7279877958b8c5c317b7f07c74f63daf15036162', '[\"*\"]', NULL, NULL, '2025-12-14 17:27:53', '2025-12-14 17:27:53'),
(20, 'App\\Models\\User', 1, 'api_token', '2e6748209b5d108d667745fb8a9fbac5cc77b4235114d1ccb5c2efcfc3d0989e', '[\"*\"]', NULL, NULL, '2025-12-14 17:35:08', '2025-12-14 17:35:08'),
(21, 'App\\Models\\User', 1, 'api_token', '1abb0dbbe157174e989449f60fc8710f13ad9b853c08b029d94eeeb7b04b91ad', '[\"*\"]', NULL, NULL, '2025-12-14 17:40:40', '2025-12-14 17:40:40'),
(22, 'App\\Models\\User', 1, 'api_token', '46568b773ad9c6ae865a7bc52e1da71cc6fea3f2c094420953deed35435134ea', '[\"*\"]', NULL, NULL, '2025-12-14 17:46:50', '2025-12-14 17:46:50'),
(23, 'App\\Models\\User', 1, 'api_token', '83443d90eb81232bc25408ada466548e1debd469fb3c03c124fdb0306a5196de', '[\"*\"]', NULL, NULL, '2025-12-14 18:14:20', '2025-12-14 18:14:20'),
(24, 'App\\Models\\User', 1, 'api_token', '64d41518d6323cdecdda9916d52c12bc37d222dae6593dbfa346a508ac8ab9c5', '[\"*\"]', NULL, NULL, '2025-12-14 18:32:30', '2025-12-14 18:32:30'),
(25, 'App\\Models\\User', 1, 'api_token', '5ff110c7982e0c6e93d0d63c0720f0bdefcc603bd73d898b99941efb78281f92', '[\"*\"]', '2025-12-14 19:11:53', NULL, '2025-12-14 18:37:05', '2025-12-14 19:11:53'),
(26, 'App\\Models\\User', 1, 'api_token', '80346f8aa69882dba798a163e5d0a1ebcaa3f82403748d89bcad5c8ac7cbce04', '[\"*\"]', NULL, NULL, '2025-12-14 20:07:57', '2025-12-14 20:07:57'),
(27, 'App\\Models\\User', 1, 'api_token', '85d1be80380bc700d72bf6f5cbcb42b0573ccf32f188fa71b41f4c37b0d3dee6', '[\"*\"]', NULL, NULL, '2025-12-14 20:07:59', '2025-12-14 20:07:59'),
(28, 'App\\Models\\User', 1, 'api_token', 'a8b385c3ba57027727649d4a58f583205f3ee6ff42680b871d43121f4b72258c', '[\"*\"]', '2025-12-14 20:08:10', NULL, '2025-12-14 20:08:09', '2025-12-14 20:08:10'),
(29, 'App\\Models\\User', 1, 'api_token', '596815b5389672901605511f5041c073a4aec2f9ed61cf50be1ea7782190ff6a', '[\"*\"]', '2025-12-14 20:45:40', NULL, '2025-12-14 20:44:02', '2025-12-14 20:45:40'),
(30, 'App\\Models\\User', 1, 'api_token', 'f249567317bc94a768204db5d666ad637a3e634228060ca4f5087caaffcca06d', '[\"*\"]', '2025-12-14 20:57:37', NULL, '2025-12-14 20:54:41', '2025-12-14 20:57:37'),
(31, 'App\\Models\\User', 1, 'api_token', '2d83e5eb33fb81e135867ad076f91f36b4d06e9801e68cd419ae0dc35d94c156', '[\"*\"]', '2025-12-16 13:35:33', NULL, '2025-12-16 13:34:50', '2025-12-16 13:35:33'),
(32, 'App\\Models\\User', 1, 'api_token', '95fec920e061b4f9a25490baf974767393687c634165efd56f427a939ec148a1', '[\"*\"]', '2025-12-16 13:50:57', NULL, '2025-12-16 13:50:57', '2025-12-16 13:50:57'),
(33, 'App\\Models\\User', 1, 'api_token', 'b6a3089f1393a15c4ca9df0924e07deaa5c1d343ea719bb9f086b72bfaf353c9', '[\"*\"]', '2025-12-16 13:53:14', NULL, '2025-12-16 13:51:43', '2025-12-16 13:53:14'),
(34, 'App\\Models\\User', 1, 'api_token', '850aa395bdf78c49f77d56b4f8d05ae77e73cd847f72e8fb24181113dd514f6f', '[\"*\"]', '2025-12-16 14:38:56', NULL, '2025-12-16 14:38:55', '2025-12-16 14:38:56'),
(35, 'App\\Models\\User', 1, 'api_token', '6666cdcc39b6c245b65686a617cee8be60cc5655beb7fc80a25aad355a8c4e5a', '[\"*\"]', '2025-12-16 14:44:56', NULL, '2025-12-16 14:43:43', '2025-12-16 14:44:56'),
(36, 'App\\Models\\User', 1, 'api_token', 'd9de319dc162c43e3c815a67a6cf8b7325b32d0264c7b09397ff7f1695a99656', '[\"*\"]', '2025-12-16 15:25:49', NULL, '2025-12-16 15:22:51', '2025-12-16 15:25:49'),
(37, 'App\\Models\\User', 3, 'api_token', 'afad503c0039cd8c2444727228f29b835a22ef10aef75245e95cd92a2cdf4cdd', '[\"*\"]', '2025-12-16 15:38:09', NULL, '2025-12-16 15:37:39', '2025-12-16 15:38:09'),
(38, 'App\\Models\\User', 3, 'api_token', 'd83a3f87cbd4f5deda83a10ead3bca4cedac23a942e37f30680789357c5832c9', '[\"*\"]', '2025-12-16 16:06:59', NULL, '2025-12-16 16:06:27', '2025-12-16 16:06:59'),
(39, 'App\\Models\\User', 2, 'api_token', 'a3887d7ad75d29945a4f9f9b4af708e662745854e4c44dfed7e49c5200e47142', '[\"*\"]', '2025-12-16 16:22:34', NULL, '2025-12-16 16:20:54', '2025-12-16 16:22:34'),
(40, 'App\\Models\\User', 2, 'api_token', 'd026c1d94d2867e98d2970de5eae9a83679ee7646d3d0f5cabcb158a621b2c9e', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:08', '2025-12-16 17:15:08'),
(41, 'App\\Models\\User', 2, 'api_token', '0fe7bfbd5b28626849b9b9cb2af7ce3bd7bf218c05e629ceac903dbb70dd22f2', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:11', '2025-12-16 17:15:11'),
(42, 'App\\Models\\User', 2, 'api_token', 'f6bb6711d4c8e4cd32b63932366dcd23799d4e046915a76b0b01b59ffdc08764', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:11', '2025-12-16 17:15:11'),
(43, 'App\\Models\\User', 2, 'api_token', '99c53c040cc5d505b6bfd02fd77247600d17074d26a53ac5d7ab185b12ea0d54', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:12', '2025-12-16 17:15:12'),
(44, 'App\\Models\\User', 2, 'api_token', '5cfad82eac862967edf4f43903b984677052ba981e8adde21e1aea32e613b153', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:13', '2025-12-16 17:15:13'),
(45, 'App\\Models\\User', 2, 'api_token', 'def836bbb8505323d159739380e01c0f224bc31bbdb8d9cae3d25f9040082ae6', '[\"*\"]', NULL, NULL, '2025-12-16 17:15:13', '2025-12-16 17:15:13'),
(46, 'App\\Models\\User', 2, 'api_token', '138b3c3f65f141a26591e214550c88ac4606e1179a5a6d0e435dda8b048a5e8d', '[\"*\"]', '2025-12-16 17:17:34', NULL, '2025-12-16 17:15:25', '2025-12-16 17:17:34'),
(47, 'App\\Models\\User', 2, 'api_token', '0d9a7074aa8f8a7cb06c9addaf6833186651f30b65247a319af5d959e085f6ee', '[\"*\"]', '2025-12-16 17:50:26', NULL, '2025-12-16 17:30:29', '2025-12-16 17:50:26'),
(48, 'App\\Models\\User', 2, 'api_token', '19c1a0c30964d14b7624e748cd18750e1b69350e609787cd9486982b8b261bf3', '[\"*\"]', '2025-12-16 18:06:05', NULL, '2025-12-16 18:06:04', '2025-12-16 18:06:05'),
(49, 'App\\Models\\User', 2, 'api_token', '9dd9c4f255707dae2896e410cf6c43801deccb90b54892b9ccc8a4a582c430c7', '[\"*\"]', '2025-12-16 18:30:17', NULL, '2025-12-16 18:26:43', '2025-12-16 18:30:17'),
(50, 'App\\Models\\User', 2, 'api_token', '80627d27e94ead44cc5c7ee4385f23db21d9ff387dbb990da6b98c463a5862df', '[\"*\"]', '2025-12-16 18:36:04', NULL, '2025-12-16 18:33:13', '2025-12-16 18:36:04'),
(51, 'App\\Models\\User', 2, 'api_token', 'bdd0da449dee217877bb39a314bdf5daf35332b71b32e3e31f32033fe60ec8c7', '[\"*\"]', '2025-12-16 18:39:34', NULL, '2025-12-16 18:39:08', '2025-12-16 18:39:34'),
(52, 'App\\Models\\User', 2, 'api_token', '00959516511bfa2acfbe38277209b3ef65ccb60f73a4f954331d4600d1b70efa', '[\"*\"]', '2025-12-16 18:40:48', NULL, '2025-12-16 18:40:23', '2025-12-16 18:40:48'),
(53, 'App\\Models\\User', 1, 'api_token', 'b445d30cf62e18784c3308b1826d2e86c97a87e99bfabc8a6b6b037e3760ac30', '[\"*\"]', '2025-12-16 18:59:07', NULL, '2025-12-16 18:57:51', '2025-12-16 18:59:07'),
(54, 'App\\Models\\User', 1, 'api_token', 'a35dae2e51b3cdeb75a791958f0046135a0c3394d03b929079aacf5b224fe59b', '[\"*\"]', '2025-12-16 19:05:38', NULL, '2025-12-16 19:05:17', '2025-12-16 19:05:38'),
(55, 'App\\Models\\User', 1, 'api_token', 'f90372899f2d9261b5a4452931b55eee014102caf5a6cd4ba2d8ad1ac1f9841d', '[\"*\"]', '2025-12-16 19:17:52', NULL, '2025-12-16 19:17:20', '2025-12-16 19:17:52'),
(56, 'App\\Models\\User', 2, 'api_token', '7127dea38f3eddb477f10ac12fd2bf28763e2a63edec567bb477ff949f3a4ae2', '[\"*\"]', '2025-12-16 19:37:05', NULL, '2025-12-16 19:36:13', '2025-12-16 19:37:05'),
(57, 'App\\Models\\User', 2, 'api_token', '499fb1aa011c70c3be67090345efefb8b6668ddd8b4859bddf718e1fe9396b33', '[\"*\"]', '2025-12-16 20:22:47', NULL, '2025-12-16 20:22:23', '2025-12-16 20:22:47'),
(58, 'App\\Models\\User', 2, 'api_token', '2fa78cd16fb699559ef30dfdece19fb098d76d1b7fc9964ac2eb816ef0590708', '[\"*\"]', '2025-12-16 20:48:52', NULL, '2025-12-16 20:48:51', '2025-12-16 20:48:52'),
(59, 'App\\Models\\User', 2, 'api_token', 'c0461a61e876bd493715600a0903b333aa50463cba3177dcba68e0b8fe7d6fca', '[\"*\"]', '2025-12-16 21:05:28', NULL, '2025-12-16 21:04:21', '2025-12-16 21:05:28'),
(60, 'App\\Models\\User', 2, 'api_token', '9082370dad8d25872f1245927f0f7a770c187cf62f482dda5a6f67f4c122a08b', '[\"*\"]', '2025-12-16 21:12:23', NULL, '2025-12-16 21:12:23', '2025-12-16 21:12:23'),
(61, 'App\\Models\\User', 2, 'api_token', 'ac1be0c489399d57e1c7830021056b8a4cc6875b2df8d3b35f6e0f517de0a0eb', '[\"*\"]', '2025-12-16 21:12:54', NULL, '2025-12-16 21:12:54', '2025-12-16 21:12:54'),
(62, 'App\\Models\\User', 2, 'api_token', '49319c41fc741f8cb14bd7ca6c2b705e8073c25f88080496f71409f4b4a86e70', '[\"*\"]', '2025-12-16 21:13:45', NULL, '2025-12-16 21:13:33', '2025-12-16 21:13:45'),
(63, 'App\\Models\\User', 2, 'api_token', '01e32b66951bf9473a13f8d9ef7b0fe7e60727c54bc252e19d05f48a28171c86', '[\"*\"]', '2025-12-16 22:03:32', NULL, '2025-12-16 22:02:13', '2025-12-16 22:03:32'),
(64, 'App\\Models\\User', 2, 'api_token', 'b6ab4984cf853c95203319aaa7644787e43f6171e6f07e38bfe39ad71721dfb1', '[\"*\"]', '2025-12-16 22:33:44', NULL, '2025-12-16 22:33:07', '2025-12-16 22:33:44'),
(65, 'App\\Models\\User', 2, 'api_token', '8371f0b08491ea32651b8b3375e675b71eaaed896cb8a6cc0e7112bce579a14b', '[\"*\"]', NULL, NULL, '2025-12-16 22:40:50', '2025-12-16 22:40:50'),
(66, 'App\\Models\\User', 2, 'api_token', 'd8f7eb373c365a4cc86ceeaea0b8f953ceb2bb670a01be2c81dcfc978046870c', '[\"*\"]', '2025-12-16 23:06:41', NULL, '2025-12-16 23:06:02', '2025-12-16 23:06:41'),
(67, 'App\\Models\\User', 2, 'api_token', '37e134f0b1291267309771e944e35cece87a4092b54e107cf3dd79f6ae7bd73d', '[\"*\"]', '2025-12-16 23:08:19', NULL, '2025-12-16 23:08:18', '2025-12-16 23:08:19'),
(68, 'App\\Models\\User', 1, 'api_token', '06c889a94bafb23c57eda589aeba64b40f6710b1e6e9423353ce9b2761a7ec7d', '[\"*\"]', '2025-12-16 23:44:45', NULL, '2025-12-16 23:44:23', '2025-12-16 23:44:45'),
(69, 'App\\Models\\User', 1, 'api_token', 'd8c85aa3906b737aa31f0fb721bfcbc2197001e3b0bc9a244561f55351daf960', '[\"*\"]', '2025-12-16 23:45:41', NULL, '2025-12-16 23:45:40', '2025-12-16 23:45:41'),
(70, 'App\\Models\\User', 1, 'api_token', '055e532abefb25b2bbd2804f2c345d10d64c15678d458ca086f2567f01c476b6', '[\"*\"]', '2025-12-17 00:06:00', NULL, '2025-12-17 00:05:38', '2025-12-17 00:06:00'),
(71, 'App\\Models\\User', 1, 'api_token', 'c1a18da7097c67fdf3fc9a56ccaa0a3b56fe25b9f87fc8827ba32c2bf644a580', '[\"*\"]', '2025-12-17 00:07:41', NULL, '2025-12-17 00:07:40', '2025-12-17 00:07:41'),
(72, 'App\\Models\\User', 1, 'api_token', '4027ec04477bebbd179a6b1ed0aac95dcbc1ebc13737a22f5cb1b47ae1b27414', '[\"*\"]', '2025-12-17 00:10:33', NULL, '2025-12-17 00:10:32', '2025-12-17 00:10:33'),
(73, 'App\\Models\\User', 1, 'api_token', 'b7abcacb490080e964e51eae913586beb48c061069c96761292b637adc33d287', '[\"*\"]', '2025-12-17 00:24:00', NULL, '2025-12-17 00:21:36', '2025-12-17 00:24:00'),
(74, 'App\\Models\\User', 1, 'api_token', 'b551002653f2723eff52471536ae2380892b534850a0225ecb2ca9b45a64098e', '[\"*\"]', '2025-12-17 00:32:23', NULL, '2025-12-17 00:30:09', '2025-12-17 00:32:23'),
(75, 'App\\Models\\User', 2, 'api_token', 'f5ff35d63d7d25e31ee299346d14f665da0b9a5e4d32456d1e837bc07405ae25', '[\"*\"]', '2025-12-17 00:56:16', NULL, '2025-12-17 00:52:57', '2025-12-17 00:56:16'),
(76, 'App\\Models\\User', 1, 'api_token', '696fd8f992e3f6b8b00043b9eccf5314129ec77fa3d751870bf790d71edf6fa2', '[\"*\"]', '2025-12-17 00:59:11', NULL, '2025-12-17 00:57:35', '2025-12-17 00:59:11'),
(77, 'App\\Models\\User', 3, 'api_token', '9127401c8a0cccc5e3be03bf80509603c8c0cfd219150ee302ac096712e1086a', '[\"*\"]', NULL, NULL, '2025-12-17 01:06:48', '2025-12-17 01:06:48'),
(78, 'App\\Models\\User', 3, 'api_token', '44ffef278bcbcc58ccddcbdf8cdea29e4ad8e93776bd4aa5036266a185027e6d', '[\"*\"]', NULL, NULL, '2025-12-17 01:06:50', '2025-12-17 01:06:50'),
(79, 'App\\Models\\User', 3, 'api_token', '4d5fcb09a1736c1589f61ec42833d9e3a5b990fc3a4448ea171770e414ddb980', '[\"*\"]', '2025-12-17 01:07:06', NULL, '2025-12-17 01:06:56', '2025-12-17 01:07:06'),
(80, 'App\\Models\\User', 3, 'api_token', '6008b1704064dbfd6d7d4fd019f6bf2e64635330f69bae17bce377fecbcc0633', '[\"*\"]', '2025-12-17 01:13:51', NULL, '2025-12-17 01:10:25', '2025-12-17 01:13:51'),
(81, 'App\\Models\\User', 2, 'api_token', '5a7075e8c70355c71e4068a3577b6f7ab290730e307da507dc79bf451bef0547', '[\"*\"]', '2025-12-17 01:21:25', NULL, '2025-12-17 01:20:20', '2025-12-17 01:21:25'),
(82, 'App\\Models\\User', 3, 'api_token', 'f8c4fef28bf340671a6e51ac869bd2c0122cc87118395203be5dc103afece68e', '[\"*\"]', '2025-12-17 01:24:51', NULL, '2025-12-17 01:23:58', '2025-12-17 01:24:51'),
(83, 'App\\Models\\User', 3, 'api_token', 'ede282471b9faf7dd7004714ebc844420718d804f55114018bcb0d657cba48ff', '[\"*\"]', '2025-12-17 01:46:11', NULL, '2025-12-17 01:28:46', '2025-12-17 01:46:11'),
(84, 'App\\Models\\User', 2, 'api_token', 'cc1e7cd4b10b6605323e7e7d56083ca37f50491178c3734295615108fd5da478', '[\"*\"]', '2025-12-17 01:47:37', NULL, '2025-12-17 01:47:12', '2025-12-17 01:47:37'),
(85, 'App\\Models\\User', 2, 'api_token', 'bc0621d3b1628169042a354b783e36f071844fe28202c0f1dc075637b147bb7b', '[\"*\"]', '2025-12-17 09:26:51', NULL, '2025-12-17 08:52:46', '2025-12-17 09:26:51'),
(86, 'App\\Models\\User', 2, 'api_token', '0ddf241dfe2200aeeed31d6ccde3e604a8f9208aee2de01fe0ce93b97ec9f108', '[\"*\"]', NULL, NULL, '2026-01-05 10:31:40', '2026-01-05 10:31:40'),
(87, 'App\\Models\\User', 2, 'api_token', '6948e33aa6a26beb679eb99e869506410384e37195d162eceb44787f6a7e973e', '[\"*\"]', '2026-01-05 10:58:57', NULL, '2026-01-05 10:31:41', '2026-01-05 10:58:57');

-- --------------------------------------------------------

--
-- Structure de la table `sessions`
--

CREATE TABLE `sessions` (
  `id` varchar(255) NOT NULL,
  `user_id` bigint(20) UNSIGNED DEFAULT NULL,
  `ip_address` varchar(45) DEFAULT NULL,
  `user_agent` text DEFAULT NULL,
  `payload` text NOT NULL,
  `last_activity` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `sessions`
--

INSERT INTO `sessions` (`id`, `user_id`, `ip_address`, `user_agent`, `payload`, `last_activity`) VALUES
('arbJcoIcFszp0upzGeRLHcLMoGdBQWVCjywnHFz8', NULL, '127.0.0.1', 'Dalvik/2.1.0 (Linux; U; Android 16; sdk_gphone64_x86_64 Build/BP41.250916.009.A1)', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoiWXJHaFI1Um00aEhURUd2azAzV1pWMEVVNUN3Wk11cUxTaW9JTlNlMyI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765719016),
('iWQjXpDwEm3Hr9zYlJmoWT7MachR2ZinOM4j3AOY', NULL, '127.0.0.1', 'Dalvik/2.1.0 (Linux; U; Android 16; sdk_gphone64_x86_64 Build/BP41.250916.009.A1)', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoiQTRrN2NBVkpwVTFOY24xWEVVMEZlamFqTE1KVHFsTUlBeUtoaHBiTiI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765719434),
('JeE9BydrWxSZ6LVnG33hjDAzQWSrieMB1avBXBYO', NULL, '127.0.0.1', 'Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Mobile Safari/537.36', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoibkdzeWFBMU5TMWtnaWxkWHpJWXByWDh5TnB2enhzZm83Y3NxS21tSiI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765717627),
('tiwhfKpKaBaAZOEkPXbm12NCu2HRyXhcAWfUyDHp', NULL, '127.0.0.1', 'Dalvik/2.1.0 (Linux; U; Android 16; sdk_gphone64_x86_64 Build/BP41.250916.009.A1)', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoiNVl4SGxFZ2dMZ0pEM0VVTWVCcEpFOHY0eTg3bm1Yd2RGbkFJWjdzZyI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765719568),
('vNrM6CGjFEHTG2szYnfAHogv6Vw8XY8xAgF6leNs', NULL, '127.0.0.1', 'Dalvik/2.1.0 (Linux; U; Android 16; sdk_gphone64_x86_64 Build/BP41.250916.009.A1)', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoicWUwYmt3bWV1RERqNjRyTVlPTkg2NXRRU25DdktqN1U3OVphcEpOcCI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765719027),
('xmD881HL4iKMdxoRSecdwdCkamq2Hr0E6BqInyi1', NULL, '127.0.0.1', 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/143.0.0.0 Safari/537.36 Edg/143.0.0.0', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoicDk2bTVWcHVtTUVHb2dvUXhsU0hVMlpFN3JHdXpNWDBLQzhBZ1lrcyI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjE6Imh0dHA6Ly8xMjcuMC4wLjE6ODAwMCI7czo1OiJyb3V0ZSI7Tjt9czo2OiJfZmxhc2giO2E6Mjp7czozOiJvbGQiO2E6MDp7fXM6MzoibmV3IjthOjA6e319fQ==', 1765678655),
('ZgX3gmEY2HT5wJWTXYzQvL7bjvXRBSH3PzrEHuRr', NULL, '127.0.0.1', 'Dalvik/2.1.0 (Linux; U; Android 16; sdk_gphone64_x86_64 Build/BP41.250916.009.A1)', 'YTozOntzOjY6Il90b2tlbiI7czo0MDoiWUFwdWlVMjY3c21pZkt5a2t2OTRhQlpKVW1IU2tmS3N6Sk5KQmFXNCI7czo5OiJfcHJldmlvdXMiO2E6Mjp7czozOiJ1cmwiO3M6MjA6Imh0dHA6Ly8xMC4wLjIuMjo4MDAwIjtzOjU6InJvdXRlIjtOO31zOjY6Il9mbGFzaCI7YToyOntzOjM6Im9sZCI7YTowOnt9czozOiJuZXciO2E6MDp7fX19', 1765719016);

-- --------------------------------------------------------

--
-- Structure de la table `users`
--

CREATE TABLE `users` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `email_verified_at` timestamp NULL DEFAULT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(255) NOT NULL DEFAULT 'user',
  `remember_token` varchar(100) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Déchargement des données de la table `users`
--

INSERT INTO `users` (`id`, `name`, `email`, `email_verified_at`, `password`, `role`, `remember_token`, `created_at`, `updated_at`) VALUES
(1, 'Ilyass Rbaai', 'ilyassrbaai@example.com', NULL, '$2y$12$TyB1flu5ZEsCRrSZxBcQheicFBEG0MF8o39NVYO6/qucX8fUpXCNe', 'user', NULL, '2025-12-14 01:15:52', '2025-12-14 01:15:52'),
(2, 'Amine EL moumen', 'amineaem@gmail.com', NULL, '$2y$12$oH1DvwtMA2ubTAR/grMFROnW9IsPs6uXx2/DNu/4/jPIdECHeQnCO', 'user', NULL, '2025-12-14 12:30:15', '2025-12-14 12:30:15'),
(3, 'amilyass', 'amilyass@gmail.com', NULL, '$2y$12$EUlXgdlXu5jmwOQmVRMAx.XEJ4XeXw0fGKi4OMMnby9XxrlC5402q', 'user', NULL, '2025-12-14 12:41:02', '2025-12-14 12:41:02');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `cache`
--
ALTER TABLE `cache`
  ADD PRIMARY KEY (`key`);

--
-- Index pour la table `cache_locks`
--
ALTER TABLE `cache_locks`
  ADD PRIMARY KEY (`key`);

--
-- Index pour la table `candidatures`
--
ALTER TABLE `candidatures`
  ADD PRIMARY KEY (`id`),
  ADD KEY `candidatures_user_id_foreign` (`user_id`),
  ADD KEY `candidatures_offre_id_foreign` (`offre_id`),
  ADD KEY `candidatures_cv_file_id_foreign` (`cv_file_id`);

--
-- Index pour la table `cv_files`
--
ALTER TABLE `cv_files`
  ADD PRIMARY KEY (`id`),
  ADD KEY `cv_files_user_id_foreign` (`user_id`);

--
-- Index pour la table `failed_jobs`
--
ALTER TABLE `failed_jobs`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `failed_jobs_uuid_unique` (`uuid`);

--
-- Index pour la table `favorites`
--
ALTER TABLE `favorites`
  ADD PRIMARY KEY (`id`),
  ADD KEY `favorites_user_id_foreign` (`user_id`),
  ADD KEY `favorites_offre_id_foreign` (`offre_id`);

--
-- Index pour la table `jobs`
--
ALTER TABLE `jobs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `jobs_queue_index` (`queue`);

--
-- Index pour la table `job_batches`
--
ALTER TABLE `job_batches`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `migrations`
--
ALTER TABLE `migrations`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `notifications`
--
ALTER TABLE `notifications`
  ADD PRIMARY KEY (`id`),
  ADD KEY `notifications_user_id_foreign` (`user_id`);

--
-- Index pour la table `offres`
--
ALTER TABLE `offres`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `personal_access_tokens`
--
ALTER TABLE `personal_access_tokens`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `personal_access_tokens_token_unique` (`token`),
  ADD KEY `personal_access_tokens_tokenable_type_tokenable_id_index` (`tokenable_type`,`tokenable_id`),
  ADD KEY `personal_access_tokens_expires_at_index` (`expires_at`);

--
-- Index pour la table `sessions`
--
ALTER TABLE `sessions`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `users_email_unique` (`email`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `candidatures`
--
ALTER TABLE `candidatures`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT pour la table `cv_files`
--
ALTER TABLE `cv_files`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=36;

--
-- AUTO_INCREMENT pour la table `failed_jobs`
--
ALTER TABLE `failed_jobs`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT pour la table `favorites`
--
ALTER TABLE `favorites`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT pour la table `jobs`
--
ALTER TABLE `jobs`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT pour la table `migrations`
--
ALTER TABLE `migrations`
  MODIFY `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT pour la table `notifications`
--
ALTER TABLE `notifications`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT pour la table `offres`
--
ALTER TABLE `offres`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT pour la table `personal_access_tokens`
--
ALTER TABLE `personal_access_tokens`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=88;

--
-- AUTO_INCREMENT pour la table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `candidatures`
--
ALTER TABLE `candidatures`
  ADD CONSTRAINT `candidatures_cv_file_id_foreign` FOREIGN KEY (`cv_file_id`) REFERENCES `cv_files` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `candidatures_offre_id_foreign` FOREIGN KEY (`offre_id`) REFERENCES `offres` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `candidatures_user_id_foreign` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Contraintes pour la table `cv_files`
--
ALTER TABLE `cv_files`
  ADD CONSTRAINT `cv_files_user_id_foreign` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Contraintes pour la table `favorites`
--
ALTER TABLE `favorites`
  ADD CONSTRAINT `favorites_offre_id_foreign` FOREIGN KEY (`offre_id`) REFERENCES `offres` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `favorites_user_id_foreign` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Contraintes pour la table `notifications`
--
ALTER TABLE `notifications`
  ADD CONSTRAINT `notifications_user_id_foreign` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
