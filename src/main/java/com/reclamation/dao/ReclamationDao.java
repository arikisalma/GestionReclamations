package com.reclamation.dao;

import com.reclamation.entity.Reclamation;
import com.reclamation.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ReclamationDao {

    // Ajouter
    public void ajouter(Reclamation reclamation) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(reclamation);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de l'ajout", e);
        }
    }

    // Rechercher par ID
    public Reclamation chercherParId(int id) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT r FROM Reclamation r JOIN FETCH r.user WHERE r.id = :id",
                            Reclamation.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    // Afficher toutes les réclamations
    public List<Reclamation> listerToutes() {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT r FROM Reclamation r JOIN FETCH r.user ORDER BY r.dateCreation DESC",
                    Reclamation.class).getResultList();
        }
    }

    // Afficher les réclamations d'un utilisateur
    public List<Reclamation> listerParUtilisateur(int userId) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT r FROM Reclamation r JOIN FETCH r.user WHERE r.user.id = :userId ORDER BY r.dateCreation DESC",
                            Reclamation.class)
                    .setParameter("userId", userId)
                    .getResultList();
        }
    }

    // Modifier
    public void modifier(Reclamation reclamation) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.merge(reclamation);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de la modification", e);
        }
    }

    // Supprimer
    public void supprimer(int id) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Reclamation reclamation =
                    session.get(Reclamation.class, id);

            if (reclamation != null) {
                session.remove(reclamation);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }
}
