
package com.reclamation.dao;

import com.reclamation.entity.Commentaire;
import com.reclamation.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CommentaireDao {

    // Ajouter un commentaire
    public void ajouter(Commentaire commentaire) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(commentaire);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de l'ajout du commentaire", e);
        }
    }

    // Afficher les commentaires d'une réclamation
    public List<Commentaire> listerParReclamation(int reclamationId) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT c FROM Commentaire c " +
                                    "JOIN FETCH c.user " +
                                    "WHERE c.reclamation.id = :id " +
                                    "ORDER BY c.dateCreation ASC",
                            Commentaire.class)
                    .setParameter("id", reclamationId)
                    .getResultList();
        }
    }

    // Rechercher un commentaire
    public Commentaire chercherParId(int id) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Commentaire.class, id);
        }
    }

    // Supprimer un commentaire
    public void supprimer(int id) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Commentaire commentaire =
                    session.get(Commentaire.class, id);

            if (commentaire != null) {
                session.remove(commentaire);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de la suppression du commentaire", e);
        }
    }
}
