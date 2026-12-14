package model;

import jakarta.persistence.*;

@Entity
@Table(name = "ordonnanceDetails")
public class OrdonnanceDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "idOrdonnance", nullable = false)
    private Ordonnance ordonnance;

    @ManyToOne
    @JoinColumn(name = "idMedicament", nullable = false)
    private Medicament medicament;

    @Column(name = "matin")
    private Integer matin;

    @Column(name = "midi")
    private Integer midi;

    @Column(name = "soir")
    private Integer soir;

    @Column(name = "duree")
    private Integer duree;

    public OrdonnanceDetails() {
    }

    public int getId() {
        return id;
    }

    public Ordonnance getOrdonnance() {
        return ordonnance;
    }

    public void setOrdonnance(Ordonnance ordonnance) {
        this.ordonnance = ordonnance;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    public Integer getMatin() {
        return matin;
    }

    public void setMatin(Integer matin) {
        this.matin = matin;
    }

    public Integer getMidi() {
        return midi;
    }

    public void setMidi(Integer midi) {
        this.midi = midi;
    }

    public Integer getSoir() {
        return soir;
    }

    public void setSoir(Integer soir) {
        this.soir = soir;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }
}