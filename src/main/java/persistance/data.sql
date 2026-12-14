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
-- 3. PATIENT
-- =========================================
INSERT INTO
    patient (
        id,
        nom,
        prenom,
        idEtatCivil,
        idSexe,
        dateNaissance
    )
VALUES
    (1, 'Rakoto', 'Jean', 1, 1, '1995-04-12'),
    (2, 'Rabe', 'Marie', 2, 2, '1988-09-23'),
    (3, 'Andria', 'Paul', 1, 1, '2001-01-15'),
    (4, 'Randria', 'Sarah', 2, 2, '1990-06-08'),
    (
        5,
        'Rasolofoniaina',
        'Michel',
        1,
        1,
        '1975-12-30'
    ),
    (6, 'Razanakoto', 'Hanta', 2, 2, '1998-03-17'),
    (7, 'Rajaonarison', 'David', 1, 1, '1982-11-05'),
    (8, 'Ravelo', 'Nathalie', 2, 2, '2003-07-21'),
    (9, 'Rakotomalala', 'Henri', 2, 1, '1965-02-14'),
    (10, 'Andrianina', 'Julie', 1, 2, '2010-10-09');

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