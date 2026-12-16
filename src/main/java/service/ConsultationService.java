package service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import model.Consultation;
import model.Parametre;
import model.Ordonnance;
import model.OrdonnanceDetails;
import model.Medicament;

import repository.ConsultationRepository;
import repository.ParametreRepository;
import repository.OrdonnanceRepository;
import repository.OrdonnanceDetailsRepository;
import repository.PatientRepository;
import repository.MedecinRepository;
import repository.HopitalRepository;
import repository.MedicamentRepository;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final ParametreRepository parametreRepository;
    private final OrdonnanceRepository ordonnanceRepository;
    private final OrdonnanceDetailsRepository ordonnanceDetailsRepository;

    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;
    private final HopitalRepository hopitalRepository;
    private final MedicamentRepository medicamentRepository;

    public ConsultationService(
            ConsultationRepository consultationRepository,
            ParametreRepository parametreRepository,
            OrdonnanceRepository ordonnanceRepository,
            OrdonnanceDetailsRepository ordonnanceDetailsRepository,
            PatientRepository patientRepository,
            MedecinRepository medecinRepository,
            HopitalRepository hopitalRepository,
            MedicamentRepository medicamentRepository) {

        this.consultationRepository = consultationRepository;
        this.parametreRepository = parametreRepository;
        this.ordonnanceRepository = ordonnanceRepository;
        this.ordonnanceDetailsRepository = ordonnanceDetailsRepository;

        this.patientRepository = patientRepository;
        this.medecinRepository = medecinRepository;
        this.hopitalRepository = hopitalRepository;
        this.medicamentRepository = medicamentRepository;
    }

    @Transactional
    public void enregistrerConsultation(
            Consultation consultation,
            Parametre parametre,
            Ordonnance ordonnance,
            List<OrdonnanceDetails> ordonnanceDetails) {

        consultation.setPatient(
                patientRepository.findById(consultation.getPatient().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Patient introuvable")));

        consultation.setMedecin(
                medecinRepository.findById(consultation.getMedecin().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Médecin introuvable")));

        consultation.setHopital(
                hopitalRepository.findById(consultation.getHopital().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Hôpital introuvable")));

        consultationRepository.save(consultation);

        if (parametre != null) {

            parametre.setConsultation(consultation);
            parametreRepository.save(parametre);
        }

        ordonnance.setConsultation(consultation);
        ordonnance.setDateCreation(LocalDateTime.now());
        ordonnanceRepository.save(ordonnance);

        if (ordonnanceDetails != null) {

            for (OrdonnanceDetails detail : ordonnanceDetails) {

                Medicament medicament = medicamentRepository.findById(
                        detail.getMedicament().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Médicament introuvable"));

                detail.setMedicament(medicament);
                detail.setOrdonnance(ordonnance);
                ordonnanceDetailsRepository.save(detail);
            }
        }
    }
}