package com.fst.gestioncours.controllers;

import com.fst.gestioncours.entities.Classe;
import com.fst.gestioncours.entities.CoursClassroom;
import com.fst.gestioncours.entities.Utilisateur;
import com.fst.gestioncours.enumerations.Niveau;
import com.fst.gestioncours.enumerations.Specialite;
import com.fst.gestioncours.services.IService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST exposant les services de l'application de gestion des cours.
 *
 * @RestController : Combine @Controller + @ResponseBody (retourne JSON directement).
 * @RequestMapping : Préfixe commun pour toutes les routes de ce contrôleur.
 * @AllArgsConstructor : Injection de dépendances via constructeur.
 * @Tag : Annotation Swagger pour grouper les endpoints.
 *
 * Toutes les méthodes sont testables via Swagger UI à l'adresse :
 * http://localhost:8080/swagger-ui.html
 */
@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Tag(name = "Gestion des Cours Classroom - FST",
     description = "API REST pour la gestion des cours, classes et utilisateurs")
public class CoursController {

    private final IService service;

    // ========================================================
    // Question a) - Ajouter un Utilisateur
    // ========================================================
    /**
     * Ajoute un nouvel utilisateur.
     * Méthode HTTP : POST
     * URL : /api/utilisateurs/ajouter
     *
     * Corps de la requête (JSON) :
     * {
     *   "prenom": "Amna",
     *   "nom": "Ammar",
     *   "password": "etudiant"
     * }
     */
    @Operation(
        summary = "Ajouter un utilisateur",
        description = "Ajoute un nouvel utilisateur (Question a)"
    )
    @PostMapping("/utilisateurs/ajouter")
    public ResponseEntity<Utilisateur> ajouterUtilisateur(
            @RequestBody Utilisateur utilisateur) {
        Utilisateur saved = service.ajouterUtilisateur(utilisateur);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ========================================================
    // Question b) - Ajouter une Classe
    // ========================================================
    /**
     * Ajoute une nouvelle classe.
     * Méthode HTTP : POST
     * URL : /api/classes/ajouter
     *
     * Corps de la requête (JSON) :
     * {
     *   "titre": "4AG1",
     *   "niveau": "QUATRIEME"
     * }
     */
    @Operation(
        summary = "Ajouter une classe",
        description = "Ajoute une nouvelle classe scolaire (Question b)"
    )
    @PostMapping("/classes/ajouter")
    public ResponseEntity<Classe> ajouterClasse(
            @RequestBody Classe c) {
        Classe saved = service.ajouterClasse(c);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ========================================================
    // Question c) - Ajouter un CoursClassroom et l'affecter à une Classe
    // ========================================================
    /**
     * Ajoute un CoursClassroom et l'affecte à une classe existante.
     * Méthode HTTP : POST
     * URL : /api/cours/ajouter/{codeClasse}
     *
     * Corps de la requête (JSON) :
     * {
     *   "specialite": "INFORMATIQUE",
     *   "nom": "Programmation C",
     *   "nbHeures": 42,
     *   "archive": false
     * }
     */
    @Operation(
        summary = "Ajouter un CoursClassroom",
        description = "Ajoute un cours et l'affecte à une classe (Question c)"
    )
    @PostMapping("/cours/ajouter/{codeClasse}")
    public ResponseEntity<CoursClassroom> ajouterCoursClassroom(
            @RequestBody CoursClassroom cc,
            @Parameter(description = "Code de la classe cible")
            @PathVariable Integer codeClasse) {
        CoursClassroom saved = service.ajouterCoursClassroom(cc, codeClasse);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ========================================================
    // Question d) - Affecter un Utilisateur à une Classe
    // ========================================================
    /**
     * Affecte un utilisateur à une classe.
     * Méthode HTTP : PUT
     * URL : /api/utilisateurs/{idUtilisateur}/affecter-classe/{codeClasse}
     */
    @Operation(
        summary = "Affecter un utilisateur à une classe",
        description = "Associe un utilisateur existant à une classe (Question d)"
    )
    @PutMapping("/utilisateurs/{idUtilisateur}/affecter-classe/{codeClasse}")
    public ResponseEntity<Void> affecterUtilisateurClasse(
            @Parameter(description = "ID de l'utilisateur")
            @PathVariable Integer idUtilisateur,
            @Parameter(description = "Code de la classe cible")
            @PathVariable Integer codeClasse) {
        service.affecterUtilisateurClasse(idUtilisateur, codeClasse);
        return ResponseEntity.ok().build();
    }

    // ========================================================
    // Question e) - Nombre d'utilisateurs par Niveau
    // ========================================================
    /**
     * Retourne le nombre d'utilisateurs pour un niveau donné.
     * Méthode HTTP : GET
     * URL : /api/utilisateurs/count-par-niveau/{niveau}
     *
     * Exemple : /api/utilisateurs/count-par-niveau/QUATRIEME
     */
    @Operation(
        summary = "Nombre d'utilisateurs par niveau",
        description = "Retourne le nombre d'utilisateurs pour un niveau donné (Question e)"
    )
    @GetMapping("/utilisateurs/count-par-niveau/{niveau}")
    public ResponseEntity<Integer> nbUtilisateursParNiveau(
            @Parameter(description = "Niveau (ex: QUATRIEME, CINQUIEME...)")
            @PathVariable Niveau niveau) {
        Integer count = service.nbUtilisateursParNiveau(niveau);
        return ResponseEntity.ok(count);
    }

    // ========================================================
    // Question f) - Désaffecter un CoursClassroom de sa Classe
    // ========================================================
    /**
     * Désaffecte un CoursClassroom de sa classe.
     * Méthode HTTP : PUT
     * URL : /api/cours/{idCours}/desaffecter
     */
    @Operation(
        summary = "Désaffecter un CoursClassroom de sa classe",
        description = "Retire le lien entre un cours et sa classe (Question f)"
    )
    @PutMapping("/cours/{idCours}/desaffecter")
    public ResponseEntity<Void> desaffecterCoursClassroomClasse(
            @Parameter(description = "ID du cours à désaffecter")
            @PathVariable Integer idCours) {
        service.desaffecterCoursClassroomClasse(idCours);
        return ResponseEntity.ok().build();
    }

    // ========================================================
    // Question g) BONUS - Archivage manuel (le scheduler est automatique)
    // ========================================================
    /**
     * Déclenche manuellement l'archivage de tous les CoursClassroom.
     * Note : L'archivage automatique se fait toutes les 60 secondes via @Scheduled.
     * Méthode HTTP : PUT
     * URL : /api/cours/archiver-tous
     */
    @Operation(
        summary = "[BONUS] Archiver tous les CoursClassroom",
        description = "Archive manuellement tous les cours (aussi déclenché automatiquement toutes les 60s via @Scheduled) - Question g"
    )
    @PutMapping("/cours/archiver-tous")
    public ResponseEntity<Void> archiverCoursClassrooms() {
        service.archiverCoursClassrooms();
        return ResponseEntity.ok().build();
    }

    // ========================================================
    // Question h) - Nombre d'heures par Spécialité et Niveau
    // ========================================================
    /**
     * Calcule le total des heures pour une spécialité et un niveau donnés.
     * Méthode HTTP : GET
     * URL : /api/cours/heures/{specialite}/{niveau}
     *
     * Exemple test : /api/cours/heures/AGRICULTURE/QUATRIEME
     */
    @Operation(
        summary = "Nombre d'heures par spécialité et niveau",
        description = "Calcule la somme des heures pour une spécialité et un niveau (Question h). Tester avec AGRICULTURE + QUATRIEME."
    )
    @GetMapping("/cours/heures/{specialite}/{niveau}")
    public ResponseEntity<Integer> nbHeuresParSpecEtNiv(
            @Parameter(description = "Spécialité (ex: INFORMATIQUE, AGRICULTURE, GENIECIVIL)")
            @PathVariable Specialite specialite,
            @Parameter(description = "Niveau (ex: QUATRIEME, CINQUIEME...)")
            @PathVariable Niveau niveau) {
        Integer heures = service.nbHeuresParSpecEtNiv(specialite, niveau);
        return ResponseEntity.ok(heures);
    }
}
