package com.fst.gestioncours.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité Utilisateur.
 * Représente un utilisateur de l'application (étudiant, enseignant, admin...).
 * Un utilisateur est affecté à exactement une Classe (relation Many-to-One).
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {

    /**
     * Identifiant auto-généré avec la stratégie IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUtilisateur;

    private String prenom;
    private String nom;
    private String password;

    /**
     * Relation Many-to-One avec Classe.
     * Plusieurs utilisateurs peuvent appartenir à une même classe.
     * JsonIgnore pour éviter les boucles infinies lors de la sérialisation JSON.
     */
    @ManyToOne
    @JsonIgnore
    private Classe classe;
}
