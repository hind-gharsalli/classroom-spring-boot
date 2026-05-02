package com.fst.gestioncours.repositories;

import com.fst.gestioncours.entities.CoursClassroom;
import com.fst.gestioncours.enumerations.Niveau;
import com.fst.gestioncours.enumerations.Specialite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository JPA pour l'entité CoursClassroom.
 * Fournit les opérations CRUD de base + requêtes personnalisées.
 */
@Repository
public interface CoursClassroomRepository extends JpaRepository<CoursClassroom, Integer> {

    /**
     * Calcule la somme des heures pour une spécialité et un niveau donnés.
     * Utilise une requête JPQL pour joindre CoursClassroom -> Classe et filtrer par spécialité et niveau.
     *
     * @param specialite La spécialité recherchée
     * @param niveau     Le niveau de classe recherché
     * @return La somme des heures d'enseignement (null si aucun cours trouvé)
     */
    @Query("SELECT SUM(cc.nbHeures) FROM CoursClassroom cc " +
           "WHERE cc.specialite = :specialite AND cc.classe.niveau = :niveau")
    Integer sumNbHeuresBySpecialiteAndNiveau(
            @Param("specialite") Specialite specialite,
            @Param("niveau") Niveau niveau
    );

    /**
     * Récupère tous les CoursClassroom non archivés.
     * Utilisé par le scheduler pour l'archivage automatique.
     *
     * @return Liste des cours non archivés
     */
    List<CoursClassroom> findByArchiveFalse();
}
