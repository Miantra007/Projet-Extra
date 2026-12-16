package controller;

import java.util.List;

import org.springframework.context.ApplicationContext;

import mg.itu.miantra.annotation.Controller;
import mg.itu.miantra.annotation.Url;
import mg.itu.miantra.annotation.WebApi;
import model.Consultation;
import model.Ordonnance;
import model.OrdonnanceDetails;
import model.Parametre;
import repository.ConsultationRepository;
import repository.HopitalRepository;
import repository.MedecinRepository;
import repository.MedicamentRepository;
import repository.OrdonnanceDetailsRepository;
import repository.OrdonnanceRepository;
import repository.ParametreRepository;
import repository.PatientRepository;
import service.ConsultationService;
import util.ModelAndView;

@Controller
public class ConsultationController {

    @Url(value = "/ajoutConsultation", method = "GET")
    public ModelAndView formConsultation(ApplicationContext springContext) {
        ModelAndView mv = new ModelAndView("form-consultation");
        PatientRepository patientRepository = springContext.getBean(PatientRepository.class);
        MedecinRepository medecinRepository = springContext.getBean(MedecinRepository.class);
        HopitalRepository hopitalRepository = springContext.getBean(HopitalRepository.class);
        MedicamentRepository medicamentRepository = springContext.getBean(MedicamentRepository.class);

        mv.addObject("patients", patientRepository.findAll());
        mv.addObject("medecins", medecinRepository.findAll());
        mv.addObject("hopitals", hopitalRepository.findAll());
        mv.addObject("medicaments", medicamentRepository.findAll());

        return mv;
    }

    @Url(value = "/enregisterConsultation", method = "POST")
    public String enregistrerConsultation(ApplicationContext springContext, Consultation consultation,
            Parametre parametre,
            Ordonnance ordonnance, List<OrdonnanceDetails> ordonnanceDetails) {

        ConsultationService service = springContext.getBean(ConsultationService.class);
        service.enregistrerConsultation(consultation, parametre, ordonnance, ordonnanceDetails);

        return "redirect:/consultations";
    }

    @Url(value = "/consultations", method = "GET")
    public ModelAndView listeConsultation(ApplicationContext springContext) {

        ModelAndView mv = new ModelAndView("liste-consultation");

        ConsultationRepository consultationRepository = springContext.getBean(ConsultationRepository.class);
        ParametreRepository parametreRepository = springContext.getBean(ParametreRepository.class);
        OrdonnanceRepository ordonnanceRepository = springContext.getBean(OrdonnanceRepository.class);
        OrdonnanceDetailsRepository ordonnanceDetailsRepository = springContext
                .getBean(OrdonnanceDetailsRepository.class);

        List<Consultation> consultations = consultationRepository.findAll();
        List<Parametre> parametres = parametreRepository.findAll();
        List<Ordonnance> ordonnances = ordonnanceRepository.findAll();
        List<OrdonnanceDetails> details = ordonnanceDetailsRepository.findAll();

        for (Consultation c : consultations) {

            for (Parametre p : parametres) {

                if (p.getConsultation().getId() == c.getId()) {
                    c.setParametre(p);
                }
            }

            for (Ordonnance o : ordonnances) {

                if (o.getConsultation().getId() == c.getId()) {

                    List<OrdonnanceDetails> detailsOrdonnance = new java.util.ArrayList<>();

                    for (OrdonnanceDetails d : details) {

                        if (d.getOrdonnance().getId() == o.getId()) {
                            detailsOrdonnance.add(d);
                        }
                    }

                    o.setDetails(detailsOrdonnance);
                    c.setOrdonnance(o);
                }
            }
        }

        mv.addObject("consultations", consultations);

        return mv;
    }
}
