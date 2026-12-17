package dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ConsultationDTO {

    private int id;
    private PatientDTO patient;
    private String hopital;
    private String medecin;
    private LocalDate dateConsultation;
    private LocalTime heure;
    private ParametreDTO parametre;
    private OrdonnanceDTO ordonnance;

    public ConsultationDTO(int id, PatientDTO patient, String hopital,
            String medecin, LocalDate dateConsultation, LocalTime heure,
            ParametreDTO parametre, OrdonnanceDTO ordonnance) {

        this.id = id;
        this.patient = patient;
        this.hopital = hopital;
        this.medecin = medecin;
        this.dateConsultation = dateConsultation;
        this.heure = heure;
        this.parametre = parametre;
        this.ordonnance = ordonnance;
    }

    public int getId() {
        return id;
    }

    public PatientDTO getPatient() {
        return patient;
    }

    public String getHopital() {
        return hopital;
    }

    public String getMedecin() {
        return medecin;
    }

    public LocalDate getDateConsultation() {
        return dateConsultation;
    }

    public LocalTime getHeure() {
        return heure;
    }

    public ParametreDTO getParametre() {
        return parametre;
    }

    public OrdonnanceDTO getOrdonnance() {
        return ordonnance;
    }
}