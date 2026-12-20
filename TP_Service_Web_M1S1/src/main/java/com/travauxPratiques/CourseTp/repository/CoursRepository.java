package com.travauxPratiques.CourseTp.repository;

import com.travauxPratiques.CourseTp.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    Optional<Cours> findById(Long id);
    Optional<Cours> findByTitre(String name);

    boolean existsByTitre(String name);
    boolean existsById(Long id);

    boolean existsByTitreAndEnseignant(String titre,String name);
    boolean existsByTitreAndEnseignantAndIdNot(String titre,String name, Long id);
}