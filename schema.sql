-- ============================================================
-- Sports Tournament Management System - Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS tournament_db;
USE tournament_db;

-- Table: teams
CREATE TABLE IF NOT EXISTS teams (
    team_id INT AUTO_INCREMENT PRIMARY KEY,
    team_name VARCHAR(100) NOT NULL,
    sport_type VARCHAR(30) NOT NULL,
    max_players INT NOT NULL DEFAULT 11
);

-- Table: players
CREATE TABLE IF NOT EXISTS players (
    player_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    sport_type VARCHAR(30) NOT NULL,
    player_type VARCHAR(20) NOT NULL,   -- 'INDIVIDUAL' or 'TEAM'
    team_id INT NULL,
    rating INT NOT NULL DEFAULT 0,
    FOREIGN KEY (team_id) REFERENCES teams(team_id) ON DELETE SET NULL
);

-- Table: tournaments
CREATE TABLE IF NOT EXISTS tournaments (
    tournament_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    sport_type VARCHAR(30) NOT NULL,
    start_date DATE NOT NULL,
    entry_fee DOUBLE NOT NULL
);

-- Table: registrations (many-to-many: players <-> tournaments)
CREATE TABLE IF NOT EXISTS registrations (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    tournament_id INT NOT NULL,
    player_id INT NOT NULL,
    registration_date DATE NOT NULL,
    FOREIGN KEY (tournament_id) REFERENCES tournaments(tournament_id) ON DELETE CASCADE,
    FOREIGN KEY (player_id) REFERENCES players(player_id) ON DELETE CASCADE,
    UNIQUE (tournament_id, player_id)
);

-- Table: matches
CREATE TABLE IF NOT EXISTS matches (
    match_id INT AUTO_INCREMENT PRIMARY KEY,
    tournament_id INT NOT NULL,
    player_a_id INT NOT NULL,
    player_b_id INT NOT NULL,
    score_a DOUBLE NOT NULL DEFAULT 0,
    score_b DOUBLE NOT NULL DEFAULT 0,
    match_date DATE NOT NULL,
    FOREIGN KEY (tournament_id) REFERENCES tournaments(tournament_id) ON DELETE CASCADE,
    FOREIGN KEY (player_a_id) REFERENCES players(player_id) ON DELETE CASCADE,
    FOREIGN KEY (player_b_id) REFERENCES players(player_id) ON DELETE CASCADE
);
