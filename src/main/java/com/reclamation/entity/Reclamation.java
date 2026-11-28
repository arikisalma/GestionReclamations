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
    private int id;

    @Column(nullable = false, length = 150)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    // EN_ATTENTE, EN_COURS, RESOLUE, REJETEE
    @Column(nullable = false, length = 20)
    private String statut = "EN_ATTENTE";

    @Column(name = "date_creation", nullable = false)
    private Timestamp dateCreation = new Timestamp(System.currentTimeMillis());

    // Plusieurs réclamations -> un utilisateur (clé étrangère user_id)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "reclamation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Commentaire> commentaires = new ArrayList<>();

    @OneToMany(mappedBy = "reclamation", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoriqueStatut> historique = new ArrayList<>();

    public Reclamation() {
    }

    public Reclamation(int id, String titre, String description,
                       String statut, Timestamp dateCreation, User user) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.dateCreation = dateCreation;
        this.user = user;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation = dateCreation; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<Commentaire> getCommentaires() { return commentaires; }
    public void setCommentaires(List<Commentaire> commentaires) { this.commentaires = commentaires; }

    public List<HistoriqueStatut> getHistorique() { return historique; }
    public void setHistorique(List<HistoriqueStatut> historique) { this.historique = historique; }
}