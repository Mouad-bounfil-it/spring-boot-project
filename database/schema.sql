-- Create database
CREATE DATABASE IF NOT EXISTS filmotheque_db;

-- Connect to the database
\c filmotheque_db;

-- Create Categorie table
CREATE TABLE IF NOT EXISTS categorie (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);

-- Create Film table
CREATE TABLE IF NOT EXISTS film (
    id SERIAL PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    description TEXT,
    anneeparution INTEGER,
    categorie_id INTEGER NOT NULL,
    CONSTRAINT fk_categorie FOREIGN KEY (categorie_id) REFERENCES categorie(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_film_categorie ON film(categorie_id);
CREATE INDEX IF NOT EXISTS idx_film_titre ON film(titre);

