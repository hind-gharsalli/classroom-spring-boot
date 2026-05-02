package com.fst.gestioncours.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fst.gestioncours.enumerations.Niveau;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Entité Classe.
 * Représente une classe scolaire appartenant à un niveau donné.
 * - Une Classe peut avoir plusieurs CoursClassroom (One-to-Many).
 * - Une Classe peut avoir plusieurs Utilisateurs (One-to-Many).
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Classe {

    /**
     * Identifiant auto-généré avec la stratégie IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codeClasse;

    private String titre;

    /**
     * Niveau de la classe, stocké en tant que String dans la BDD.
     */
    @Enumerated(EnumType.STRING)
    private Niveau niveau;

    /**
     * Liste des CoursClassroom affectés à cette classe.
     * mappedBy indique que CoursClassroom est le propriétaire de la relation.
     * JsonIgnore pour éviter les boucles infinies.
     */
    @OneToMany(mappedBy = "classe", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<CoursClassroom> coursClassrooms;

    /**
     * Liste des utilisateurs appartenant à cette classe.
     * JsonIgnore pour éviter les boucles infinies.
     */
    @OneToMany(mappedBy = "classe", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Utilisateur> utilisateurs;
}
