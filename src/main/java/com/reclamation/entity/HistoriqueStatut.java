package com.reclamation.entity;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "historique_statut")
public class HistoriqueStatut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "ancien_statut", length = 20)
    private String ancienStatut;

    @Column(name = "nouveau_statut", nullable = false, length = 20)
    private String nouveauStatut;

    @Column(name = "date_modification", nullable = false)
    private Timestamp dateModification = new Timestamp(System.currentTimeMillis());

    @ManyToOne
    @JoinColumn(name = "reclamation_id", nullable = false)
    private Reclamation reclamation;

    public HistoriqueStatut() {
    }

    public HistoriqueStatut(int id, String ancienStatut,
                            String nouveauStatut,
                            Timestamp dateModification,
                            Reclamation reclamation) {
        this.id = id;
        this.ancienStatut = ancienStatut;
        this.nouveauStatut = nouveauStatut;
        this.dateModification = dateModification;
        this.reclamation = reclamation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAncienStatut() { return ancienStatut; }
    public void setAncienStatut(String ancienStatut) { this.ancienStatut = ancienStatut; }

    public String getNouveauStatut() { return nouveauStatut; }
    public void setNouveauStatut(String nouveauStatut) { this.nouveauStatut = nouveauStatut; }

    public Timestamp getDateModification() { return dateModification; }
    public void setDateModification(Timestamp dateModification) { this.dateModification = dateModification; }

    public Reclamation getReclamation() { return reclamation; }
    public void setReclamation(Reclamation reclamation) { this.reclamation = reclamation; }
}