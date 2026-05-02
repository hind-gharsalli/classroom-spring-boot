package com.fst.gestioncours.services;

import com.fst.gestioncours.entities.Classe;
import com.fst.gestioncours.entities.CoursClassroom;
import com.fst.gestioncours.entities.Utilisateur;
import com.fst.gestioncours.enumerations.Niveau;
import com.fst.gestioncours.enumerations.Specialite;

/**
 * Interface de service définissant toutes les opérations métier
 * de l'application de gestion de cours Classroom.
 */
public interface IService {

    // ========================
    // Partie II - Question a)
    // ========================
    /**
     * Ajoute un nouvel utilisateur dans la base de données.
     *
     * @param utilisateur L'utilisateur à ajouter
     * @return L'utilisateur sauvegardé avec son idUtilisateur auto-généré
     */
    Utilisateur ajouterUtilisateur(Utilisateur utilisateur);

    // ========================
    // Partie II - Question b)
    // ========================
    /**
     * Ajoute une nouvelle classe dans la base de données.
     *
     * @param c La classe à ajouter
     * @return La classe sauvegardée avec son codeClasse auto-généré
     */
    Classe ajouterClasse(Classe c);

    // ========================
    // Partie II - Question c)
    // ========================
    /**
     * Ajoute un CoursClassroom et l'affecte à une classe existante.
     *
     * @param cc         Le cours à ajouter
     * @param codeClasse L'identifiant de la classe à laquelle affecter le cours
     * @return Le CoursClassroom sauvegardé avec son idCours auto-généré
     */
    CoursClassroom ajouterCoursClassroom(CoursClassroom cc, Integer codeClasse);

    // ========================
    // Partie II - Question d)
    // ========================
    /**
     * Affecte un utilisateur à une classe.
     *
     * @param idUtilisateur L'identifiant de l'utilisateur
     * @param codeClasse    L'identifiant de la classe
     */
    void affecterUtilisateurClasse(Integer idUtilisateur, Integer codeClasse);

    // ========================
    // Partie II - Question e)
    // ========================
    /**
     * Retourne le nombre d'utilisateurs appartenant aux classes d'un niveau donné.
     *
     * @param nv Le niveau recherché
     * @return Le nombre d'utilisateurs pour ce niveau
     */
    Integer nbUtilisateursParNiveau(Niveau nv);

    // ========================
    // Partie II - Question f)
    // ========================
    /**
     * Désaffecte un CoursClassroom de sa classe (met la classe à null).
     *
     * @param idCours L'identifiant du cours à désaffecter
     */
    void desaffecterCoursClassroomClasse(Integer idCours);

    // ========================
    // Partie II - Question g) BONUS
    // ========================
    /**
     * Archive tous les CoursClassroom existants (archive = true).
     * Déclenché automatiquement toutes les 60 secondes par Spring Scheduler.
     */
    void archiverCoursClassrooms();

    // ========================
    // Partie II - Question h)
    // ========================
    /**
     * Calcule le nombre total d'heures enseignées pour une spécialité et un niveau donnés.
     *
     * @param sp La spécialité
     * @param nv Le niveau
     * @return La somme des heures (nbHeures) pour cette spécialité et ce niveau
     */
    Integer nbHeuresParSpecEtNiv(Specialite sp, Niveau nv);
}
