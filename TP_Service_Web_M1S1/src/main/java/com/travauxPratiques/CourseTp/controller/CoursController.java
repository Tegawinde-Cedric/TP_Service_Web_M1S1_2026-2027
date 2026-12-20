package com.travauxPratiques.CourseTp.controller;

import com.travauxPratiques.CourseTp.dto.CoursCreateDTO;
import com.travauxPratiques.CourseTp.dto.CoursResponseDTO;
import com.travauxPratiques.CourseTp.dto.PatchOperation;
import com.travauxPratiques.CourseTp.service.CoursService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Tag(name = "Cours", description = "Gestion des cours universitaires")
@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
public class CoursController {

    private final CoursService coursService;

    @Operation(summary = "Créer un cours", description = "Retourne 409 si le couple (titre, enseignant) existe déjà.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cours créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "409", description = "Conflit : cours déjà administré par cet enseignant")
    })
    @PostMapping
    public ResponseEntity<CoursResponseDTO> create(@Valid @RequestBody CoursCreateDTO dto) {
        CoursResponseDTO cours = coursService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cours);
    }

    @Operation(summary = "Récupérer un cours par ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cours trouvé"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CoursResponseDTO> getCours(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getCours(id));
    }

    @Operation(summary = "Lister tous les cours")
    @ApiResponse(responseCode = "200", description = "Liste complète des cours")
    @GetMapping
    public ResponseEntity<List<CoursResponseDTO>> getAll() {
        return ResponseEntity.ok(coursService.getAllCours());
    }

    @Operation(summary = "Remplacer complètement un cours (PUT)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cours remplacé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable"),
            @ApiResponse(responseCode = "409", description = "Conflit titre + enseignant")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CoursResponseDTO> modifier(@PathVariable Long id, @Valid @RequestBody CoursCreateDTO dto) {
        return ResponseEntity.ok(coursService.modifier(id, dto));
    }

    @Operation(summary = "Supprimer un cours")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Cours supprimé"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        coursService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Modifier partiellement un cours (JSON Patch RFC 6902)")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            description = "Tableau d'opérations RFC 6902 (`application/json-patch+json`)",
            content = @Content(
                    mediaType = "application/json-patch+json",
                    array = @ArraySchema(schema = @Schema(implementation = PatchOperation.class)),
                    examples = @ExampleObject(
                            name = "Mise à jour volumeHoraire et actif",
                            value = """
                                    [
                                      { "op": "replace", "path": "/volumeHoraire", "value": 40 },
                                      { "op": "replace", "path": "/actif", "value": false }
                                    ]
                                    """
                    )
            )
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cours mis à jour"),
            @ApiResponse(responseCode = "400", description = "Opération, chemin ou valeur invalide"),
            @ApiResponse(responseCode = "404", description = "Cours introuvable"),
            @ApiResponse(responseCode = "409", description = "Conflit titre + enseignant")
    })
    @PatchMapping(value = "/{id}", consumes = "application/json-patch+json")
    public ResponseEntity<CoursResponseDTO> patch(
            @PathVariable Long id,
            @RequestBody List<PatchOperation> operations) {
        return ResponseEntity.ok(coursService.patchCours(id, operations));
    }

    @Operation(summary = "Lister les cours avec pagination et tri")
    @ApiResponse(responseCode = "200", description = "Page de cours")
    @GetMapping("/pages")
    public ResponseEntity<Page<CoursResponseDTO>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 100),
                Sort.by(sortDirection, sortBy)
        );

        return ResponseEntity.ok(coursService.getCoursPagines(pageable));
    }

}
