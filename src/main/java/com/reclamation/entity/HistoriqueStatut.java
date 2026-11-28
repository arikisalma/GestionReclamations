
package com.reclamation.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "historique_statuts")
public class HistoriqueStatut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ancien_statut", length = 30)
    private String ancienStatut;

    @Column(name = "nouveau_statut", nullable = false, length = 30)
    private String nouveauStatut;

    @Column(name = "date_modification", nullable = false)
    private Timestamp dateModification =
            new Timestamp(System.currentTimeMillis());

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reclamation_id", nullable = false)
    private Reclamation reclamation;

    // Constructeur vide obligatoire pour Hibernate
    public HistoriqueStatut() {
    }

    // Constructeur avec paramètres
    public HistoriqueStatut(String ancienStatut,
                            String nouveauStatut,
                            Reclamation reclamation) {
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.reclamation = reclamation;
    }

    // Getters et Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAncienStatut() {
        return ancienStatut;
    }

    public void setAncienStatut(String ancienStatut) {
        this.ancienStatut = ancienStatut;
    }

    public String getNouveauStatut() {
        return nouveauStatut;
    }

    public void setNouveauStatut(String nouveauStatut) {
        this.nouveauStatut = nouveauStatut;
    }

    public Timestamp getDateModification() {
        return dateModification;
    }

    public void setDateModification(Timestamp dateModification) {
        this.dateModification = dateModification;
    }

    public Reclamation getReclamation() {
        return reclamation;
    }

    public void setReclamation(Reclamation reclamation) {
        this.reclamation = reclamation;
    }
}
