package com.reclamation.entity;

import jakarta.persistence.*;

import java.sql.Timestamp;

@Entity
@Table(name = "commentaires")
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String contenu;

    @Column(name = "date_creation", nullable = false)
    private Timestamp dateCreation = new Timestamp(System.currentTimeMillis());

    // Auteur du commentaire
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "reclamation_id", nullable = false)
    private Reclamation reclamation;

    public Commentaire() {
    }

    public Commentaire(int id, String contenu,
                       Timestamp dateCreation,
                       User user, Reclamation reclamation) {
        this.id = id;
        this.contenu = contenu;
        this.dateCreation = dateCreation;
        this.user = user;
        this.reclamation = reclamation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getContenu() { return contenu; }
    public void setContenu(String contenu) { this.contenu = contenu; }

    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation = dateCreation; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Reclamation getReclamation() { return reclamation; }
    public void setReclamation(Reclamation reclamation) { this.reclamation = reclamation; }
}