package com.travauxPratiques.CourseTp.mapper;

import com.travauxPratiques.CourseTp.dto.CoursCreateDTO;
import com.travauxPratiques.CourseTp.dto.CoursResponseDTO;
import com.travauxPratiques.CourseTp.entity.Cours;
import org.springframework.stereotype.Component;

@Component
public class CoursMapper {

    /*Conversion de CoursCreateDTO en Cours(entity)*/
    public Cours toEntity(CoursCreateDTO dto)
    {
        if(dto==null){
            return null;
        }
        Cours cours = new Cours();
        cours.setTitre(dto.getTitre());
        cours.setEnseignant(dto.getEnseignant());
        cours.setVolumeHoraire(dto.getVolumeHoraire());
        cours.setActif(dto.getActif());

        return cours;
    }

    /*Conversion de Cours(entity) en CoursResponseDTO*/
    public CoursResponseDTO toResponseDTO(Cours cours)
    {
        if(cours == null){ return null;}

        CoursResponseDTO dto = new CoursResponseDTO();

        dto.setId(cours.getId());
        dto.setTitre(cours.getTitre());
        dto.setVolumeHoraire(cours.getVolumeHoraire());
        dto.setEnseignant(cours.getEnseignant());
        dto.setActif(cours.getActif());

        return dto;
    }
}
