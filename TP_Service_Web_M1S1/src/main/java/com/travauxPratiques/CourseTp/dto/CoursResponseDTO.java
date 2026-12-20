package com.travauxPratiques.CourseTp.dto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Représentation retournée d'un cours")
public class CoursResponseDTO {

    @Schema(description = "Identifiant unique", example = "1")
    private Long id;
    @Schema(description = "Titre du cours", example = "Architecture Logicielle")
    private String titre;
    @Schema(description = "Nom de l'enseignant", example = "Dr. NONGUERMA")
    private String enseignant;
    @Schema(description = "Volume horaire", example = "72")
    private Integer volumeHoraire;
    @Schema(description = "Indique si le cours est actif", example = "true")
    private Boolean actif;

    public CoursResponseDTO(){}
    public CoursResponseDTO(Long id, String titre, String enseignant, Integer volumeHoraire, Boolean actif) {
        this.id = id;
        this.titre = titre;
        this.enseignant = enseignant;
        this.volumeHoraire = volumeHoraire;
        this.actif = actif;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Boolean getActif(){ return this.actif;}
    public void setActif(Boolean estActif){ this.actif = estActif;}
}
