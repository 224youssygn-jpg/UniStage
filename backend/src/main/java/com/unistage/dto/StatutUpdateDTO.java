package com.unistage.dto;

import com.unistage.entity.StatutCandidature;
import jakarta.validation.constraints.NotNull;

public class StatutUpdateDTO {

    @NotNull(message = "Le statut est obligatoire")
    private StatutCandidature statut;

    public StatutUpdateDTO() {}

    public StatutUpdateDTO(StatutCandidature statut) {
        this.statut = statut;
    }

    public StatutCandidature getStatut() { return statut; }
    public void setStatut(StatutCandidature statut) { this.statut = statut; }
}
