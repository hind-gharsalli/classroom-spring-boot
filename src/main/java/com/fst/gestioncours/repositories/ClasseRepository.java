package com.fst.gestioncours.repositories;

import com.fst.gestioncours.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository JPA pour l'entité Classe.
 * Fournit les opérations CRUD de base.
 */
@Repository
public interface ClasseRepository extends JpaRepository<Classe, Integer> {
}
