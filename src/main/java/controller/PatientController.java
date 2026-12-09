package controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;

import org.springframework.context.ApplicationContext;

import mg.itu.miantra.annotation.Controller;
import mg.itu.miantra.annotation.Url;
import mg.itu.miantra.annotation.WebApi;

import service.PatientService;
import util.ModelAndView;
import model.Patient;
import repository.EtatCivilRepository;
import repository.SexeRepository;
import messageBroker.Producer;

@Controller
public class PatientController {

    @Url(value = "/", method = "GET")
    public ModelAndView index(ApplicationContext springContext) {
        ModelAndView mv = new ModelAndView("liste-patient");
        PatientService patientService = springContext.getBean(PatientService.class);
        List<Patient> patients = patientService.lister();
        mv.addObject("patients", patients);
        return mv;
    }

    @Url(value = "/ajoutPatient", method = "GET")
    public ModelAndView formAjoutPatient(ApplicationContext springContext, String param, Integer id) {
        ModelAndView mv = new ModelAndView("form-patient");
        EtatCivilRepository etatCivilRepository = springContext.getBean(EtatCivilRepository.class);
        SexeRepository sexeRepository = springContext.getBean(SexeRepository.class);
        PatientService patientService = springContext.getBean(PatientService.class);
        if (param != null && id != null) {
            Patient p = patientService.trouver(id);
            mv.addObject("patient", p);
            mv.addObject("param", param);
        }
        mv.addObject("etatCivils", etatCivilRepository.findAll());
        mv.addObject("sexe", sexeRepository.findAll());
        return mv;
    }

    @Url(value = "/enregisterPatient", method = "POST")
    public String enregistrerPatient(ApplicationContext springContext, Patient p) {
        PatientService patientService = springContext.getBean(PatientService.class);
        Patient patientEnregistre = patientService.enregistrer(p);
        int id = patientEnregistre.getId();

        // Envoyer l'ID à RabbitMQ
        Producer.envoyerPatient(id);

        return "redirect:/";
    }

    @Url(value = "/fichePatient", method = "GET")
    public ModelAndView trouverPatient(ApplicationContext springContext, int id) {
        ModelAndView mv = new ModelAndView("fiche-patient");
        PatientService patientService = springContext.getBean(PatientService.class);
        Patient p = patientService.trouver(id);
        mv.addObject("patient", p);
        return mv;
    }

    @Url(value = "/supprimerPatient", method = "GET")
    public String supprimerPatient(ApplicationContext springContext, int id) {
        PatientService patientService = springContext.getBean(PatientService.class);
        Path dossier = Paths.get("/usr/local/cdn/patients/" + id);
        try {
            if (Files.exists(dossier)) {
                try (java.util.stream.Stream<Path> chemins = Files.walk(dossier)) {

                    chemins.sorted(Comparator.reverseOrder())
                            .forEach(chemin -> {
                                try {
                                    Files.delete(chemin);
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            });
                }
            }
            patientService.supprimer(id);
            return "redirect:/";
        } catch (Exception e) {
            return "redirect:/";

        }
    }

    @Url(value = "/modifierPatient", method = "POST")
    public String modifierPatient(ApplicationContext springContext, Patient p) {
        PatientService patientService = springContext.getBean(PatientService.class);
        patientService.enregistrer(p);
        return "redirect:/";
    }

    @Url(value = "/api/patients", method = "GET")
    @WebApi
    public List<Patient> getAllPatients(ApplicationContext springContext) {
        PatientService patientService = springContext.getBean(PatientService.class);
        return patientService.lister();
    }
}