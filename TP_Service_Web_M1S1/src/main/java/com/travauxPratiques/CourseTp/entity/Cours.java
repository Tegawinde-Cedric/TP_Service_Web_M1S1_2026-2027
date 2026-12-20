package com.travauxPratiques.CourseTp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "cours")
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Column(nullable = false)
    private String titre;

    @NotBlank(message = "L'enseignant est obligatoire")
    @Column(nullable = false)
    private String enseignant;

    @NotNull(message = "Le volume horaire est obligatoire")
    @Positive(message = "Le volume horaire doit être strictement supérieur à 0")
    @Column(name = "volume_horaire", nullable = false)
    private Integer volumeHoraire;

    @NotNull(message = "Le statut actif est obligatoire")
    @Column(nullable = false)
    private Boolean actif;

    public Cours() {
    }

    public Cours(Long id, String titre, String enseignant,
                 Integer volumeHoraire, Boolean actif) {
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

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }

}
