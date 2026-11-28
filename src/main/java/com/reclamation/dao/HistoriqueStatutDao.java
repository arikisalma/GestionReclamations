package com.reclamation.dao;

import com.reclamation.entity.HistoriqueStatut;
import com.reclamation.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HistoriqueStatutDao {

    // Ajouter un historique
    public void ajouter(HistoriqueStatut historique) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(historique);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Erreur lors de l'ajout de l'historique", e);
        }
    }

    // Afficher l'historique d'une réclamation
    public List<HistoriqueStatut> listerParReclamation(int reclamationId) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM HistoriqueStatut h " +
                                    "WHERE h.reclamation.id = :id " +
                                    "ORDER BY h.dateModification DESC",
                            HistoriqueStatut.class)
                    .setParameter("id", reclamationId)
                    .getResultList();
        }
    }

    // Rechercher un historique par ID
    public HistoriqueStatut chercherParId(int id) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.get(HistoriqueStatut.class, id);
        }
    }
}
