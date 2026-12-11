CREATE DATABASE IF NOT EXISTS pharmacie_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pharmacie_db;

CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) DEFAULT 'PHARMACIEN'
);

CREATE TABLE fournisseur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    telephone VARCHAR(20),
    adresse VARCHAR(255)
);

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


CREATE TABLE commande (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date_commande DATETIME DEFAULT CURRENT_TIMESTAMP,
    quantite INT NOT NULL,
    statut VARCHAR(30) DEFAULT 'EN_ATTENTE',
    medicament_id INT NOT NULL,
    utilisateur_id INT NOT NULL,
    FOREIGN KEY (medicament_id) REFERENCES medicament(id) ON DELETE CASCADE,
    FOREIGN KEY (utilisateur_id) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Données de test
INSERT INTO utilisateur (username, password, role) VALUES ('admin', '1234', 'ADMIN');
INSERT INTO fournisseur (nom, telephone, adresse) VALUES ('PharmaDist Maroc', '0522001122', 'Casablanca');
INSERT INTO medicament (nom, prix, quantite_stock, fournisseur_id) VALUES ('Doliprane 1000mg', 25.50, 100, 1);
