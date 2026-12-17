package dto;

public class OrdonnanceDetailsDTO {

    private String medicament;
    private Integer matin;
    private Integer midi;
    private Integer soir;
    private Integer duree;

    public OrdonnanceDetailsDTO(String medicament, Integer matin,
            Integer midi, Integer soir, Integer duree) {

        this.medicament = medicament;
        this.matin = matin;
        this.midi = midi;
        this.soir = soir;
        this.duree = duree;
    }

    public String getMedicament() {
        return medicament;
    }

    public Integer getMatin() {
        return matin;
    }

    public Integer getMidi() {
        return midi;
    }

    public Integer getSoir() {
        return soir;
    }

    public Integer getDuree() {
        return duree;
    }
}