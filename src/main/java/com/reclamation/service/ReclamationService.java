
package com.reclamation.service;

import com.reclamation.dao.ReclamationDao;
import com.reclamation.dao.CommentaireDao;
import com.reclamation.dao.HistoriqueStatutDao;

import com.reclamation.entity.Reclamation;
import com.reclamation.entity.Commentaire;
import com.reclamation.entity.HistoriqueStatut;
import com.reclamation.entity.User;

import java.util.List;

public class ReclamationService {

    private final ReclamationDao reclamationDAO = new ReclamationDao();
    private final CommentaireDao commentaireDAO = new CommentaireDao();
    private final HistoriqueStatutDao historiqueStatutDAO = new HistoriqueStatutDao();

    // Créer une réclamation
    public void creerReclamation(String titre, String description, User utilisateur) {

        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre est obligatoire.");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("La description est obligatoire.");
        }

        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur non connecté.");
        }

        Reclamation reclamation = new Reclamation();
        reclamation.setTitre(titre);
        reclamation.setDescription(description);
        reclamation.setStatut("EN_ATTENTE");
        reclamation.setUser(utilisateur);

        reclamationDAO.ajouter(reclamation);
    }

    // Lister toutes les réclamations
    public List<Reclamation> listerToutes() {
        return reclamationDAO.listerToutes();
    }

    // Lister les réclamations d'un utilisateur
    public List<Reclamation> listerParUtilisateur(int userId) {
        return reclamationDAO.listerParUtilisateur(userId);
    }

    // Chercher une réclamation par son ID
    public Reclamation chercherParId(int id) {
        return reclamationDAO.chercherParId(id);
    }

    // Modifier une réclamation
    public void modifier(Reclamation reclamation, User utilisateur) {

        if (reclamation == null || utilisateur == null) {
            throw new IllegalArgumentException("Données invalides.");
        }

        Reclamation existante = reclamationDAO.chercherParId(reclamation.getId());

        if (existante == null) {
            throw new IllegalArgumentException("Réclamation introuvable.");
        }

        if (existante.getUser().getId() != utilisateur.getId()) {
            throw new SecurityException("Accès interdit.");
        }

        existante.setTitre(reclamation.getTitre());
        existante.setDescription(reclamation.getDescription());

        reclamationDAO.modifier(existante);
    }

    // Supprimer une réclamation
    public void supprimer(int id, User utilisateur) {

        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur non connecté.");
        }

        Reclamation existante = reclamationDAO.chercherParId(id);

        if (existante == null) {
            throw new IllegalArgumentException("Réclamation introuvable.");
        }

        if (existante.getUser().getId() != utilisateur.getId()) {
            throw new SecurityException("Accès interdit.");
        }

        reclamationDAO.supprimer(id);
    }

    // Changer le statut d'une réclamation (administrateur)
    public void changerStatut(int id, String nouveauStatut) {

        if (nouveauStatut == null) {
            throw new IllegalArgumentException("Statut obligatoire.");
        }

        // Les statuts autorisés dans le projet
        List<String> statutsValides = List.of(
                "EN_ATTENTE",
                "EN_COURS",
                "RESOLUE",
                "REJETEE"
        );

        if (!statutsValides.contains(nouveauStatut)) {
            throw new IllegalArgumentException("Statut invalide.");
        }

        Reclamation reclamation = reclamationDAO.chercherParId(id);

        if (reclamation == null) {
            throw new IllegalArgumentException("Réclamation introuvable.");
        }

        String ancienStatut = reclamation.getStatut();

        reclamation.setStatut(nouveauStatut);
        reclamationDAO.modifier(reclamation);

        HistoriqueStatut historique = new HistoriqueStatut();
        historique.setAncienStatut(ancienStatut);
        historique.setNouveauStatut(nouveauStatut);
        historique.setReclamation(reclamation);

        historiqueStatutDAO.ajouter(historique);
    }

    // Ajouter un commentaire
    public void ajouterCommentaire(int reclamationId, String contenu, User utilisateur) {

        if (contenu == null || contenu.trim().isEmpty()) {
            throw new IllegalArgumentException("Le commentaire est obligatoire.");
        }

        if (utilisateur == null) {
            throw new IllegalArgumentException("Utilisateur non connecté.");
        }

        Reclamation reclamation = reclamationDAO.chercherParId(reclamationId);

        if (reclamation == null) {
            throw new IllegalArgumentException("Réclamation introuvable.");
        }

        if (!"ADMIN".equals(utilisateur.getRole())
                && reclamation.getUser().getId() != utilisateur.getId()) {
            throw new SecurityException("Accès interdit.");
        }

        Commentaire commentaire = new Commentaire();
        commentaire.setContenu(contenu);
        commentaire.setUser(utilisateur);
        commentaire.setReclamation(reclamation);

        commentaireDAO.ajouter(commentaire);
    }

    // Lister les commentaires d'une réclamation
    public List<Commentaire> listerCommentaires(int reclamationId) {
        return commentaireDAO.listerParReclamation(reclamationId);
    }

    // Lister l'historique des statuts
    public List<HistoriqueStatut> listerHistorique(int reclamationId) {
        return historiqueStatutDAO.listerParReclamation(reclamationId);
    }
}
