-- =========================================
-- 1. ETAT CIVIL
-- =========================================
INSERT INTO
    etatCivil (id, libelle)
VALUES
    (1, 'Célibataire'),
    (2, 'Marié(e)');

-- =========================================
-- 2. SEXE
-- =========================================
INSERT INTO
    sexe (id, libelle)
VALUES
    (1, 'Masculin'),
    (2, 'Féminin');

-- =========================================
-- 4. MEDECIN
-- =========================================
INSERT INTO
    medecin (id, nom)
VALUES
    (1, 'Rasoa'),
    (2, 'Andry'),
    (3, 'Rakoto'),
    (4, 'Naina'),
    (5, 'Hery');

-- =========================================
-- 5. HOPITAL
-- =========================================
INSERT INTO
    hopital (id, nom)
VALUES
    (1, 'HJRA'),
    (2, 'HOMI'),
    (3, 'CHU Befelatanana'),
    (4, 'CHU Anosiala');

-- =========================================
-- 8. MEDICAMENT
-- =========================================
INSERT INTO
    medicament (id, libelle)
VALUES
    (1, 'Paracetamol'),
    (2, 'Amoxicilline'),
    (3, 'Ibuprofene'),
    (4, 'Vitamine C'),
    (5, 'Omeprazole'),
    (6, 'Cetirizine'),
    (7, 'Metformine'),
    (8, 'Aspirine'),
    (9, 'Loratadine'),
    (10, 'Fer');