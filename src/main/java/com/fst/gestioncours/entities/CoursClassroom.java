package com.fst.gestioncours.entities;

import com.fst.gestioncours.enumerations.Specialite;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité CoursClassroom.
 * Représente un cours créé dans un Classroom pour une spécialité donnée.
 * - Un CoursClassroom appartient à exactement une Classe (Many-to-One).
 * - La spécialité est stockée en tant que String dans la BDD.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CoursClassroom {

    /**
     * Identifiant auto-généré avec la stratégie IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCours;

    /**
     * Spécialité du cours, stockée en tant que String dans la BDD.
     */
    @Enumerated(EnumType.STRING)
    private Specialite specialite;

    private String nom;
    private Integer nbHeures;
    private Boolean archive;

    /**
     * Relation bidirectionnelle Many-to-One avec Classe.
     * Un CoursClassroom ne peut être affecté qu'à une et une seule Classe.
     * Une Classe peut avoir plusieurs CoursClassroom.
     */
    @ManyToOne
    private Classe classe;
}
