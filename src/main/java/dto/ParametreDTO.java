package dto;

public class ParametreDTO {

    private Double temperature;
    private Integer tensionSystolique;
    private Integer tensionDiastolique;
    private Integer pulsation;
    private Double poids;
    private Double taille;

    public ParametreDTO(Double temperature, Integer tensionSystolique,
            Integer tensionDiastolique, Integer pulsation,
            Double poids, Double taille) {

        this.temperature = temperature;
        this.tensionSystolique = tensionSystolique;
        this.tensionDiastolique = tensionDiastolique;
        this.pulsation = pulsation;
        this.poids = poids;
        this.taille = taille;
    }

    public Double getTemperature() {
        return temperature;
    }

    public Integer getTensionSystolique() {
        return tensionSystolique;
    }

    public Integer getTensionDiastolique() {
        return tensionDiastolique;
    }

    public Integer getPulsation() {
        return pulsation;
    }

    public Double getPoids() {
        return poids;
    }

    public Double getTaille() {
        return taille;
    }
}