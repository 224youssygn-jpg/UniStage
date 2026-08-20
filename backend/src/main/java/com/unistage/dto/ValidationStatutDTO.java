package com.unistage.dto;

import com.unistage.entity.StatutValidation;
import jakarta.validation.constraints.NotNull;

public class ValidationStatutDTO {

    @NotNull(message = "Le statut de validation est obligatoire")
    private StatutValidation statutValidation;

    public ValidationStatutDTO() {}

    public ValidationStatutDTO(StatutValidation statutValidation) {
        this.statutValidation = statutValidation;
    }

    public StatutValidation getStatutValidation() { return statutValidation; }
    public void setStatutValidation(StatutValidation statutValidation) { this.statutValidation = statutValidation; }
}
