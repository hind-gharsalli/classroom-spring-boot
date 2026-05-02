package com.fst.gestioncours.services;

import com.fst.gestioncours.entities.Classe;
import com.fst.gestioncours.entities.CoursClassroom;
import com.fst.gestioncours.entities.Utilisateur;
import com.fst.gestioncours.enumerations.Niveau;
import com.fst.gestioncours.enumerations.Specialite;
import com.fst.gestioncours.repositories.ClasseRepository;
import com.fst.gestioncours.repositories.CoursClassroomRepository;
import com.fst.gestioncours.repositories.UtilisateurRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du service IService.
 * Contient la logique métier de l'application de gestion des cours.
 *
 * @Service : Indique à Spring que cette classe est un composant de la couche service.
 * @Transactional : Toutes les méthodes sont exécutées dans une transaction.
 * @Slf4j : Fournit un logger via Lombok.
 * @AllArgsConstructor : Injection de dépendances via constructeur (recommandé).
 */
@Service
@Transactional
@Slf4j
@AllArgsConstructor
public class ServiceImpl implements IService {

    private final UtilisateurRepository utilisateurRepository;
    private final ClasseRepository classeRepository;
    private final CoursClassroomRepository coursClassroomRepository;

    // ========================================================
    // Question a) - Ajouter un utilisateur
    // ========================================================
    /**
     * {@inheritDoc}
     */
    @Override
    public Utilisateur ajouterUtilisateur(Utilisateur utilisateur) {
        log.info("Ajout de l'utilisateur : {} {}", utilisateur.getPrenom(), utilisateur.getNom());
        return utilisateurRepository.save(utilisateur);
    }

    // ========================================================
    // Question b) - Ajouter une classe
    // ========================================================
    /**
     * {@inheritDoc}
     */
    @Override
    public Classe ajouterClasse(Classe c) {
        log.info("Ajout de la classe : {}", c.getTitre());
        return classeRepository.save(c);
    }

    // ========================================================
    // Question c) - Ajouter un CoursClassroom et l'affecter à une classe
    // ========================================================
    /**
     * {@inheritDoc}
     *
     * Démarche :
     * 1. Récupérer la classe par son codeClasse.
     * 2. Affecter la classe au CoursClassroom.
     * 3. Sauvegarder le CoursClassroom.
     */
    @Override
    public CoursClassroom ajouterCoursClassroom(CoursClassroom cc, Integer codeClasse) {
        log.info("Ajout du cours '{}' et affectation à la classe {}", cc.getNom(), codeClasse);

        // Récupérer la classe cible
        Classe classe = classeRepository.findById(codeClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable avec codeClasse = " + codeClasse));

        // Affecter la classe au cours
        cc.setClasse(classe);

        return coursClassroomRepository.save(cc);
    }

    // ========================================================
    // Question d) - Affecter un utilisateur à une classe
    // ========================================================
    /**
     * {@inheritDoc}
     *
     * Démarche :
     * 1. Récupérer l'utilisateur par son idUtilisateur.
     * 2. Récupérer la classe par son codeClasse.
     * 3. Associer la classe à l'utilisateur et sauvegarder.
     */
    @Override
    public void affecterUtilisateurClasse(Integer idUtilisateur, Integer codeClasse) {
        log.info("Affectation de l'utilisateur {} à la classe {}", idUtilisateur, codeClasse);

        Utilisateur utilisateur = utilisateurRepository.findById(idUtilisateur)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec id = " + idUtilisateur));

        Classe classe = classeRepository.findById(codeClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable avec codeClasse = " + codeClasse));

        utilisateur.setClasse(classe);
        utilisateurRepository.save(utilisateur);

        log.info("Utilisateur {} {} affecté à la classe '{}'",
                utilisateur.getPrenom(), utilisateur.getNom(), classe.getTitre());
    }

    // ========================================================
    // Question e) - Nombre d'utilisateurs par niveau
    // ========================================================
    /**
     * {@inheritDoc}
     */
    @Override
    public Integer nbUtilisateursParNiveau(Niveau nv) {
        log.info("Calcul du nombre d'utilisateurs pour le niveau : {}", nv);
        return utilisateurRepository.countUtilisateursByNiveau(nv);
    }

    // ========================================================
    // Question f) - Désaffecter un CoursClassroom de sa classe
    // ========================================================
    /**
     * {@inheritDoc}
     *
     * Démarche :
     * 1. Récupérer le CoursClassroom par son idCours.
     * 2. Mettre la référence classe à null (désaffectation).
     * 3. Sauvegarder le CoursClassroom mis à jour.
     */
    @Override
    public void desaffecterCoursClassroomClasse(Integer idCours) {
        log.info("Désaffectation du CoursClassroom {} de sa classe", idCours);

        CoursClassroom cc = coursClassroomRepository.findById(idCours)
                .orElseThrow(() -> new RuntimeException("CoursClassroom introuvable avec id = " + idCours));

        cc.setClasse(null);
        coursClassroomRepository.save(cc);

        log.info("CoursClassroom '{}' désaffecté avec succès", cc.getNom());
    }

    // ========================================================
    // Question g) BONUS - Archiver tous les CoursClassrooms (Scheduler)
    // ========================================================
    /**
     * {@inheritDoc}
     *
     * @Scheduled(fixedRate = 60000) : Déclenche la méthode toutes les 60 secondes (60 000 ms).
     *
     * Démarche :
     * 1. Récupérer tous les CoursClassroom.
     * 2. Mettre archive = true pour chacun.
     * 3. Sauvegarder les modifications via saveAll().
     */
    @Override
    @Scheduled(fixedRate = 60000)
    public void archiverCoursClassrooms() {
        log.info("=== [SCHEDULER] Déclenchement de l'archivage automatique des CoursClassroom ===");

        List<CoursClassroom> tousLesCours = coursClassroomRepository.findAll();

        if (tousLesCours.isEmpty()) {
            log.info("[SCHEDULER] Aucun CoursClassroom à archiver.");
            return;
        }

        // Archiver tous les cours
        tousLesCours.forEach(cc -> cc.setArchive(true));
        coursClassroomRepository.saveAll(tousLesCours);

        log.info("[SCHEDULER] {} CoursClassroom(s) archivé(s) avec succès.", tousLesCours.size());
    }

    // ========================================================
    // Question h) - Nombre d'heures par spécialité et niveau
    // ========================================================
    /**
     * {@inheritDoc}
     *
     * Démarche :
     * 1. Déléguer au repository qui exécute une requête JPQL avec SUM().
     * 2. Retourner 0 si aucun cours trouvé (évite NullPointerException).
     */
    @Override
    public Integer nbHeuresParSpecEtNiv(Specialite sp, Niveau nv) {
        log.info("Calcul des heures pour la spécialité '{}' et le niveau '{}'", sp, nv);

        Integer total = coursClassroomRepository.sumNbHeuresBySpecialiteAndNiveau(sp, nv);

        // Retourner 0 si aucun cours trouvé (SUM retourne null sur ensemble vide)
        return (total != null) ? total : 0;
    }
}
