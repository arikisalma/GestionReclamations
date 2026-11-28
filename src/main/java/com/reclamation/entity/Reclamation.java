package com.reclamation.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reclamations")
public class Reclamation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "titre", nullable = false, length = 150)
    private String titre;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    // EN_ATTENTE, EN_COURS, RESOLUE, REJETEE
    @Column(name = "statut", nullable = false, length = 30)
    private String statut = "EN_ATTENTE";

    @Column(name = "date_creation", nullable = false)
    private Timestamp dateCreation =
            new Timestamp(System.currentTimeMillis());

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(
            mappedBy = "reclamation",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Commentaire> commentaires = new ArrayList<>();

    @OneToMany(
            mappedBy = "reclamation",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<HistoriqueStatut> historique = new ArrayList<>();

    // Constructeur vide obligatoire pour Hibernate
    public Reclamation() {
    }

    // Constructeur avec paramètres
    public Reclamation(String titre, String description, User user) {
        this.titre = titre;
        this.description = description;
        this.user = user;
        this.statut = "EN_ATTENTE";
    }

    // Getters et Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Timestamp getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Timestamp dateCreation) {
        this.dateCreation = dateCreation;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Commentaire> getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(List<Commentaire> commentaires) {
        this.commentaires = commentaires;
    }

    public List<HistoriqueStatut> getHistorique() {
        return historique;
    }

    public void setHistorique(List<HistoriqueStatut> historique) {
        this.historique = historique;
    }

    // Compatibilité avec les classes utilisant getHistoriques()
    public List<HistoriqueStatut> getHistoriques() {
        return historique;
    }

    public void setHistoriques(List<HistoriqueStatut> historiques) {
        this.historique = historiques;
    }
}
