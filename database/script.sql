CREATE DATABASE IF NOT EXISTS racecontrol
    CHARACTER SET utf8mb4;
USE racecontrol;

CREATE TABLE IF NOT EXISTS piloto (
    numero INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    pontos INT NOT NULL DEFAULT 0,
    categoria VARCHAR(20) NOT NULL,
    equipe VARCHAR(100),
    meses_experiencia INT,
    CHECK (numero > 0),
    CHECK (pontos >= 0),
    CHECK (
        (categoria = 'PROFISSIONAL' AND equipe IS NOT NULL
         AND CHAR_LENGTH(TRIM(equipe)) > 0 AND meses_experiencia IS NULL)
        OR
        (categoria = 'INICIANTE' AND equipe IS NULL
         AND meses_experiencia IS NOT NULL AND meses_experiencia >= 0)
    )
) ENGINE=InnoDB;
