package model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "parametre")
public class Parametre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "idConsultation", nullable = false)
    private Consultation consultation;

    @Column(name = "temperature", precision = 4, scale = 1)
    private BigDecimal temperature;

    @Column(name = "tensionSystolique")
    private Integer tensionSystolique;

    @Column(name = "tensionDiastolique")
    private Integer tensionDiastolique;

    @Column(name = "pulsation")
    private Integer pulsation;

    @Column(name = "poids", precision = 5, scale = 2)
    private BigDecimal poids;

    @Column(name = "taille", precision = 5, scale = 2)
    private BigDecimal taille;

    public Parametre() {
    }

    public int getId() {
        return id;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }

    public Integer getTensionSystolique() {
        return tensionSystolique;
    }

    public void setTensionSystolique(Integer tensionSystolique) {
        this.tensionSystolique = tensionSystolique;
    }

    public Integer getTensionDiastolique() {
        return tensionDiastolique;
    }

    public void setTensionDiastolique(Integer tensionDiastolique) {
        this.tensionDiastolique = tensionDiastolique;
    }

    public Integer getPulsation() {
        return pulsation;
    }

    public void setPulsation(Integer pulsation) {
        this.pulsation = pulsation;
    }

    public BigDecimal getPoids() {
        return poids;
    }

    public void setPoids(BigDecimal poids) {
        this.poids = poids;
    }

    public BigDecimal getTaille() {
        return taille;
    }

    public void setTaille(BigDecimal taille) {
        this.taille = taille;
    }
}