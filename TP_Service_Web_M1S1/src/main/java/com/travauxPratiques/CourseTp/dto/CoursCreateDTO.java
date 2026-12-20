package com.travauxPratiques.CourseTp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Payload de création ou de remplacement complet (PUT) d'un cours")
public class CoursCreateDTO {

    @Schema(description = "Titre du cours", example = "Architecture Logicielle")
    @NotBlank(message = "Ce champs ne peut etre vide ")
    private String titre;

    @Schema(description = "Nom de l'enseignant responsable", example = "Dr. DAMA")
    @NotBlank(message = "Veuillez renseigner le nom de l'enseignant")
    private String enseignant;

    @Schema(description = "Volume horaire en heures (strictement positif)", example = "24")
    @NotNull(message = "Le volume horaire est obligatoire")
    private Integer volumeHoraire;

    @Schema(description = "État d'activation du cours", example = "true")
    @NotNull(message = "Mentionner le statut")
    private Boolean actif = true;

    public CoursCreateDTO(){}
    public CoursCreateDTO(String titre, String enseignant, Integer volumeHoraire, Boolean actif) {
        this.titre = titre;
        this.enseignant = enseignant;
        this.volumeHoraire = volumeHoraire;
        this.actif = actif;
    }
    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(String enseignant) {
        this.enseignant = enseignant;
    }

    public Integer getVolumeHoraire() {
        return volumeHoraire;
    }

    public void setVolumeHoraire(Integer volumeHoraire) {
        this.volumeHoraire = volumeHoraire;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }
}
