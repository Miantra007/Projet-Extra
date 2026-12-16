package model;

import jakarta.persistence.*;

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

    @Column(name = "temperature", columnDefinition = "DECIMAL(4,1)")
    private Double temperature;

    @Column(name = "tensionSystolique")
    private Integer tensionSystolique;

    @Column(name = "tensionDiastolique")
    private Integer tensionDiastolique;

    @Column(name = "pulsation")
    private Integer pulsation;

    @Column(name = "poids", columnDefinition = "DECIMAL(5,2)")
    private Double poids;

    @Column(name = "taille", columnDefinition = "DECIMAL(5,2)")
    private Double taille;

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

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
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

    public Double getPoids() {
        return poids;
    }

    public void setPoids(Double poids) {
        this.poids = poids;
    }

    public Double getTaille() {
        return taille;
    }

    public void setTaille(Double taille) {
        this.taille = taille;
    }
}