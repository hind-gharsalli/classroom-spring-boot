package com.fst.gestioncours.repositories;

import com.fst.gestioncours.entities.Utilisateur;
import com.fst.gestioncours.enumerations.Niveau;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository JPA pour l'entité Utilisateur.
 * Fournit les opérations CRUD de base + requêtes personnalisées.
 */
@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {

    /**
     * Compte le nombre d'utilisateurs appartenant à une classe d'un niveau donné.
     * Utilise une requête JPQL pour joindre Utilisateur -> Classe et filtrer par niveau.
     *
     * @param niveau Le niveau de classe recherché
     * @return Le nombre d'utilisateurs pour ce niveau
     */
    @Query("SELECT COUNT(u) FROM Utilisateur u WHERE u.classe.niveau = :niveau")
    Integer countUtilisateursByNiveau(@Param("niveau") Niveau niveau);
}
