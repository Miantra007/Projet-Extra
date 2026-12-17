package dto;

import java.time.LocalDateTime;
import java.util.List;

public class OrdonnanceDTO {

    private LocalDateTime dateCreation;
    private String observation;
    private List<OrdonnanceDetailsDTO> details;

    public OrdonnanceDTO(LocalDateTime dateCreation, String observation,
            List<OrdonnanceDetailsDTO> details) {
        this.dateCreation = dateCreation;
        this.observation = observation;
        this.details = details;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public String getObservation() {
        return observation;
    }

    public List<OrdonnanceDetailsDTO> getDetails() {
        return details;
    }
}