CREATE DATABASE IF NOT EXISTS pharmacie_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pharmacie_db;

-- Table des utilisateurs
CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    login VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) DEFAULT 'PHARMACIEN'
);

-- Table des fournisseurs
CREATE TABLE fournisseur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    telephone VARCHAR(20),
    adresse VARCHAR(255),
    email VARCHAR(100)
);

-- Table des médicaments
CREATE TABLE medicament (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prix DECIMAL(10, 2) NOT NULL,
    quantite_stock INT NOT NULL DEFAULT 0,
    date_peremption DATE NULL,
    fournisseur_nom VARCHAR(100) NULL,
    fournisseur_id INT,
    FOREIGN KEY (fournisseur_id) REFERENCES fournisseur(id) ON DELETE SET NULL
);

-- Table des commandes
CREATE TABLE commande (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_commande DATETIME DEFAULT CURRENT_TIMESTAMP,
    quantite INT NOT NULL,
    total DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    medicament_id INT NOT NULL,
    utilisateur_id INT NOT NULL,
    FOREIGN KEY (medicament_id) REFERENCES medicament(id) ON DELETE CASCADE,
    FOREIGN KEY (utilisateur_id) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Données de test initiales
INSERT INTO utilisateur (nom, login, password, role) 
VALUES ('Administrateur', 'admin', '1234', 'ADMIN');

INSERT INTO fournisseur (nom, telephone, adresse, email) 
VALUES ('PharmaDist Maroc', '0522001122', 'Casablanca', 'contact@pharmadist.ma');

INSERT INTO medicament (nom, prix, quantite_stock, date_peremption, fournisseur_nom, fournisseur_id) VALUES
('Doliprane 1000mg', 25.50, 100, '2027-12-31', 'PharmaDist Maroc', 1),
('Augmentin 1g', 85.00, 50, '2027-06-15', 'PharmaDist Maroc', 1),
('Aspegic 1000mg', 22.00, 120, '2027-09-20', 'PharmaDist Maroc', 1),
('Smecta 3g', 34.50, 80, '2028-01-10', 'PharmaDist Maroc', 1),
('Spasfon Lyoc 80mg', 41.00, 60, '2027-11-30', 'PharmaDist Maroc', 1),
('Ventoline 100µg', 56.00, 35, '2027-04-25', 'PharmaDist Maroc', 1);
