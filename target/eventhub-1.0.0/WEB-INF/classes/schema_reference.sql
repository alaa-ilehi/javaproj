CREATE DATABASE IF NOT EXISTS eventhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE eventhub;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(50) NOT NULL,
  last_name VARCHAR(50) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role VARCHAR(20) DEFAULT 'STUDENT',
  created_at DATETIME,
  active TINYINT(1) DEFAULT 1
);

CREATE TABLE IF NOT EXISTS events (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150),
  description_fr TEXT,
  description_en TEXT,
  description_ar TEXT,
  category VARCHAR(30),
  location VARCHAR(200),
  event_date DATETIME,
  capacity INT,
  registered_count INT DEFAULT 0,
  image_url VARCHAR(500),
  created_at DATETIME,
  active TINYINT(1) DEFAULT 1
);

INSERT INTO events (title, description_fr, description_en, description_ar, category, location, event_date, capacity, registered_count, image_url, created_at, active) VALUES
('Forum des start-ups', 'Rencontrez des fondateurs, découvrez des opportunités de stage et échangez sur l’entrepreneuriat tunisien.', 'Meet founders, explore internship opportunities, and network around Tunisian entrepreneurship.', 'التقِ بالمؤسسين واستكشف فرص التدريب وتبادل الأفكار حول ريادة الأعمال التونسية.', 'CONFERENCE', 'Amphithéâtre A, ESPRIT', '2025-09-10 18:00:00', 120, 24, 'https://images.unsplash.com/photo-1521747116042-5a810fda9664?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Atelier UX design', 'Apprenez les bases du design d’expérience utilisateur avec des cas pratiques.', 'Learn UX design fundamentals with hands-on exercises.', 'تعرّف على أساسيات تصميم تجربة المستخدم من خلال تمارين تطبيقية.', 'WORKSHOP', 'Salle des conférences, INSAT', '2025-10-05 14:00:00', 40, 16, 'https://images.unsplash.com/photo-1504384308090-c894fdcc538d?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Soirée interculturelle', 'Une soirée conviviale avec musique, cuisine locale et échanges culturels.', 'A friendly evening with music, local cuisine, and cultural exchange.', 'سهرة ودية بالموسيقى والمأكولات المحلية وتبادل ثقافي.', 'SOCIAL', 'Campus de l\'ENIT', '2025-11-14 20:00:00', 200, 98, 'https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Hackathon GreenTech', 'Construisez des solutions durables pour les défis environnementaux au campus.', 'Build sustainable solutions for environmental challenges on campus.', 'ابتكر حلولاً مستدامة لتحديات البيئة في الحرم الجامعي.', 'HACKATHON', 'Salle 12, Université de la Manouba', '2025-12-02 09:00:00', 80, 34, 'https://images.unsplash.com/photo-1518770660439-4636190af475?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Tournoi de basketball', 'Un tournoi étudiant amical pour les équipes du campus et les clubs locaux.', 'A friendly student basketball tournament for campus teams and local clubs.', 'بطولة كرة سلة صديقة للطلاب بين فرق الحرم الجامعي والأندية المحلية.', 'SPORT', 'Gymnase central, Université de Tunis', '2026-01-18 17:30:00', 100, 58, 'https://images.unsplash.com/photo-1517649763962-0c623066013b?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Festival de musique', 'Des groupes étudiants jouent sur scène et partagent une ambiance festive.', 'Student bands perform on stage and share a festive atmosphere.', 'عروض فرق طلابية على المسرح وأجواء احتفالية مميزة.', 'CULTURAL', 'Jardin botanique de Carthage', '2026-02-10 19:00:00', 180, 112, 'https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Masterclass leadership', 'Perfectionnez vos compétences en leadership avec des experts du secteur.', 'Sharpen your leadership skills with industry experts.', 'طوّر مهارات القيادة لديك مع خبراء من القطاع.', 'CONFERENCE', 'Amphi B, IHEC Carthage', '2026-03-07 16:00:00', 70, 27, 'https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Bootcamp digital', 'Initiez-vous aux outils numériques indispensables pour les projets étudiants.', 'Get introduced to essential digital tools for student projects.', 'تعرف على أدوات الرقمية الأساسية لمشاريع الطلاب.', 'WORKSHOP', 'Espace multimédia, ISG Tunis', '2026-03-28 10:00:00', 60, 41, 'https://images.unsplash.com/photo-1519389950473-47ba0277781c?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Ciné-débat', 'Projection d’un documentaire suivi d’un débat sur les enjeux sociaux.', 'Documentary screening followed by a debate on social issues.', 'عرض فيلم وثائقي يليه مناقشة حول القضايا الاجتماعية.', 'SOCIAL', 'Salle 8, Campus de Sfax', '2026-04-12 18:30:00', 90, 53, 'https://images.unsplash.com/photo-1517602302552-471fe67acf66?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Challenge IA', 'Travaillez en équipe pour développer une application basée sur l’IA.', 'Work in teams to build an AI-based application.', 'اعمل ضمن فريق لبناء تطبيق يعتمد على الذكاء الاصطناعي.', 'HACKATHON', 'Laboratoire 5, ENIT', '2026-05-21 09:00:00', 50, 22, 'https://images.unsplash.com/photo-1519389950473-47ba0277781c?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Randonnée universitaire', 'Une journée sportive pour explorer les paysages autour du campus.', 'A sporty day to explore landscapes around campus.', 'يوم رياضي لاستكشاف المناظر حول الحرم الجامعي.', 'SPORT', 'Point de rendez-vous, Université de Carthage', '2026-06-10 08:30:00', 120, 75, 'https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=900&q=80', NOW(), 1),
('Exposition graphique', 'Explorez des projets créatifs d’étudiants en arts visuels.', 'Explore creative student projects in visual arts.', 'اكتشف مشاريع طلابية إبداعية في الفنون البصرية.', 'CULTURAL', 'Galerie d\'art, Tunis', '2026-06-25 14:00:00', 150, 64, 'https://images.unsplash.com/photo-1496317899792-9d7dbcd928a1?auto=format&fit=crop&w=900&q=80', NOW(), 1);
