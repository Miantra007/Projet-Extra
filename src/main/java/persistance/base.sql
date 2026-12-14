CREATE DATABASE patient;

USE patient;

CREATE TABLE etatCivil (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL
);

CREATE TABLE sexe (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(20) NOT NULL
);

CREATE TABLE patient (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    idEtatCivil INT NOT NULL,
    idSexe INT NOT NULL,
    dateNaissance DATE NOT NULL,
    FOREIGN KEY (idEtatCivil) REFERENCES etatCivil(id),
    FOREIGN KEY (idSexe) REFERENCES sexe(id)
);

CREATE TABLE medecin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(20) NOT NULL
);

CREATE TABLE hopital (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(20) NOT NULL
);

CREATE TABLE consultation (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idPatient int NOT NULL,
    idHopital int NOT NULL,
    idMedecin int NOT NULL,
    dateConsultation DATE NOT NULL,
    heure TIME NOT NULL,
    Foreign Key (idPatient) REFERENCES patient(id),
    Foreign Key (idMedecin) REFERENCES medecin(id),
    Foreign Key (idHopital) REFERENCES hopital(id)
);

CREATE TABLE parametre (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idConsultation INT NOT NULL,
    temperature DECIMAL(4, 1),
    tensionSystolique INT,
    tensionDiastolique INT,
    pulsation INT,
    poids DECIMAL(5, 2),
    taille DECIMAL(5, 2),
    FOREIGN KEY (idConsultation) REFERENCES consultation(id)
);

CREATE TABLE medicament (
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(20) NOT NULL
);

CREATE TABLE ordonnance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idConsultation INT NOT NULL,
    dateCreation DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    observation TEXT,
    FOREIGN KEY (idConsultation) REFERENCES consultation(id)
);

CREATE Table ordonnanceDetails(
    id INT AUTO_INCREMENT PRIMARY KEY,
    idOrdonnance int NOT NULL,
    idMedicament int NOT NULL,
    matin int,
    midi int,
    soir INT,
    duree int,
    Foreign Key (idOrdonnance) REFERENCES ordonnance(id),
    Foreign Key (idMedicament) REFERENCES medicament(id),
    CHECK (matin >= 0),
    CHECK (midi >= 0),
    CHECK (soir >= 0),
    CHECK (duree > 0)
);

-- CREATE TABLE role (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     libelle VARCHAR(50)
-- );
-- CREATE TABLE users (
--     id INT AUTO_INCREMENT PRIMARY KEY,
--     idRole INT NOT NULL,
--     nom VARCHAR(50),
--     prenom VARCHAR(50),
--     email VARCHAR(50),
--     mdp VARCHAR(255),
--     telephone VARCHAR(50),
--     FOREIGN KEY (id_role) REFERENCES role(id)
-- );