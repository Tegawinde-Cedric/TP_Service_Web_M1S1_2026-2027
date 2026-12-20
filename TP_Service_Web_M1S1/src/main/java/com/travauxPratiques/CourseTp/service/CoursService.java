package com.travauxPratiques.CourseTp.service;

import com.travauxPratiques.CourseTp.dto.CoursCreateDTO;
import com.travauxPratiques.CourseTp.dto.CoursResponseDTO;
import com.travauxPratiques.CourseTp.dto.PatchOperation;
import com.travauxPratiques.CourseTp.entity.Cours;
import com.travauxPratiques.CourseTp.exception.CoursConflictException;
import com.travauxPratiques.CourseTp.exception.CoursNotFoundException;
import com.travauxPratiques.CourseTp.mapper.CoursMapper;
import com.travauxPratiques.CourseTp.repository.CoursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CoursService {

    private final CoursMapper coursMapper;
    private final CoursRepository coursRepository;

    /* Fonction de creation d'un cours*/
    public CoursResponseDTO create(CoursCreateDTO dto) {
        String titre = dto.getTitre() == null ? null : dto.getTitre().trim();
        String enseignant = dto.getEnseignant() == null ? null : dto.getEnseignant().trim();

        if (titre == null || titre.isEmpty()) {
            throw new IllegalArgumentException("Le titre est necessaire");
        }
        if (enseignant == null || enseignant.isEmpty()) {
            throw new IllegalArgumentException("L'enseignant doit être mentionné");
        }
        if (dto.getVolumeHoraire() == null || dto.getVolumeHoraire() <= 0) {
            throw new IllegalArgumentException("Le volume horaire est obligatoire et doit être strictement positif");
        }
        if (coursRepository.existsByTitreAndEnseignant(titre, enseignant)) {
            throw new CoursConflictException("L'enseignant administre déjà ce cours !!");
        }

        Cours cours = coursMapper.toEntity(dto);
        cours.setTitre(titre);
        cours.setEnseignant(enseignant);

        Cours saved = coursRepository.save(cours);
        return coursMapper.toResponseDTO(saved);
    }

    /*Fonction de recuperation de tous les cours*/
    public List<CoursResponseDTO> getAllCours()
    {
        List<Cours> cours = coursRepository.findAll();

        return cours.stream().map(coursMapper::toResponseDTO).collect(Collectors.toList());
    }

    /*Fonction de lecture d'un cours particulier(ou recuperation d'un cours)*/
    public CoursResponseDTO getCours(Long id)
    {
        Cours cours = coursRepository.findById(id).orElseThrow(
                () -> new CoursNotFoundException("Le cours est inexistant")
        );
        return coursMapper.toResponseDTO(cours);
    }

    /*Fonction de modification d'un cours*/
    public CoursResponseDTO modifier(Long id, CoursCreateDTO dto) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new CoursNotFoundException("Ce cours n'existe pas encore !!"));

        String titre = dto.getTitre() == null ? null : dto.getTitre().trim();
        String enseignant = dto.getEnseignant() == null ? null : dto.getEnseignant().trim();

        if (titre == null || titre.isEmpty()) {
            throw new IllegalArgumentException("Le titre est necessaire");
        }
        if (enseignant == null || enseignant.isEmpty()) {
            throw new IllegalArgumentException("L'enseignant doit être mentionné");
        }
        if (dto.getVolumeHoraire() == null || dto.getVolumeHoraire() <= 0) {
            throw new IllegalArgumentException("Le volume horaire est obligatoire et doit être strictement positif");
        }
        if (coursRepository.existsByTitreAndEnseignantAndIdNot(titre, enseignant, cours.getId())) {
            throw new CoursConflictException("L'enseignant administre déjà ce cours !!");
        }

        cours.setTitre(titre);
        cours.setEnseignant(enseignant);
        cours.setVolumeHoraire(dto.getVolumeHoraire());
        cours.setActif(dto.getActif());

        Cours saved = coursRepository.save(cours);
        return coursMapper.toResponseDTO(saved);
    }

    /*Fonction de suppression*/
    public void supprimer(Long id)
    {
        Cours cours = coursRepository.findById(id).orElseThrow(
                () -> new CoursNotFoundException("Ce cours n'existe pas"));
        coursRepository.deleteById(id);
    }

    /* Fonction de modification partielle (RFC 6902 - JSON Patch) */
    public CoursResponseDTO patchCours(Long id, List<PatchOperation> operations) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new CoursNotFoundException("Cours non trouvé"));

        if (operations == null || operations.isEmpty()) {
            throw new IllegalArgumentException("La liste d'opérations JSON Patch est vide");
        }

        for (PatchOperation operation : operations) {
            if (operation == null || operation.op() == null || operation.path() == null) {
                throw new IllegalArgumentException("Opération JSON Patch invalide");
            }

            if (!"replace".equals(operation.op())) {
                throw new IllegalArgumentException("Opération non supportée : " + operation.op());
            }

            switch (operation.path()) {
                case "/titre" -> {
                    if (!(operation.value() instanceof String titre) || titre.trim().isEmpty()) {
                        throw new IllegalArgumentException("Valeur invalide pour /titre");
                    }
                    cours.setTitre(titre.trim());
                }
                case "/enseignant" -> {
                    if (!(operation.value() instanceof String enseignant) || enseignant.trim().isEmpty()) {
                        throw new IllegalArgumentException("Valeur invalide pour /enseignant");
                    }
                    cours.setEnseignant(enseignant.trim());
                }
                case "/volumeHoraire" -> {
                    if (!(operation.value() instanceof Number volume) || volume.intValue() <= 0) {
                        throw new IllegalArgumentException("Le volume horaire doit être supérieur à 0");
                    }
                    cours.setVolumeHoraire(volume.intValue());
                }
                case "/actif" -> {
                    if (!(operation.value() instanceof Boolean actif)) {
                        throw new IllegalArgumentException("Valeur booléenne attendue pour /actif");
                    }
                    cours.setActif(actif);
                }
                default -> throw new IllegalArgumentException("Chemin non supporté : " + operation.path());
            }
        }

        if (coursRepository.existsByTitreAndEnseignant(cours.getTitre(), cours.getEnseignant())) {
            coursRepository.findByTitre(cours.getTitre())
                    .filter(existant -> !existant.getId().equals(cours.getId())
                            && existant.getEnseignant().equals(cours.getEnseignant()))
                    .ifPresent(existant -> {
                        throw new CoursConflictException("L'enseignant administre déjà ce cours !!");
                    });
        }

        Cours saved = coursRepository.save(cours);
        return coursMapper.toResponseDTO(saved);
    }

    /*Pagination*/
    public Page<CoursResponseDTO> getCoursPagines(Pageable pageable) {
        return coursRepository.findAll(pageable)
                .map(coursMapper::toResponseDTO);
    }

}
