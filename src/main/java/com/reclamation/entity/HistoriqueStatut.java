package com.reclamation.entity;

import java.sql.Timestamp;

public class HistoriqueStatut {

    private int id;
    private String ancienStatut;
    private String nouveauStatut;
    private Timestamp dateModification;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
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
