package com.unistage.dto;

import jakarta.validation.constraints.NotNull;

public class CandidatureRequestDTO {

    @NotNull(message = "L'ID de l'offre de stage est obligatoire")
    private Long offreStageId;

    private String lettreMotivation;

    public CandidatureRequestDTO() {}

    public CandidatureRequestDTO(Long offreStageId, String lettreMotivation) {
        this.offreStageId = offreStageId;
        this.lettreMotivation = lettreMotivation;
    }

    public Long getOffreStageId() { return offreStageId; }
    public void setOffreStageId(Long offreStageId) { this.offreStageId = offreStageId; }
    public String getLettreMotivation() { return lettreMotivation; }
    public void setLettreMotivation(String lettreMotivation) { this.lettreMotivation = lettreMotivation; }
}
