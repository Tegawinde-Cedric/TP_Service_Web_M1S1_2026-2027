package com.travauxPratiques.CourseTp.dto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Opération JSON Patch conforme RFC 6902 (seul 'replace' est supporté)")
public record PatchOperation(@Schema(description = "Opération RFC 6902", example = "replace", allowableValues = {"replace"})
                             String op,@Schema(description = "Chemin JSON Pointer cible", example = "/volumeHoraire",
        allowableValues = {"/titre", "/enseignant", "/volumeHoraire", "/actif"}) String path,@Schema(description = "Nouvelle valeur associée au chemin", example = "40") Object value) {
}
