package com.reclamation.dao;

import com.reclamation.entity.User;
import com.reclamation.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDao {

    // Enregistrer un utilisateur
    public void save(User user) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Erreur lors de l'enregistrement de l'utilisateur.", e
            );
        }
    }

    // Chercher un utilisateur par email
    public User findByEmail(String email) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM User u WHERE u.email = :email", User.class
            ).setParameter("email", email).uniqueResult();
        }
    }

    // Chercher un utilisateur par ID
    public User findById(Integer id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, id);
        }
    }

    // Lister tous les utilisateurs
    public List<User> findAll() {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM User ORDER BY id DESC", User.class
            ).list();
        }
    }

    // Modifier un utilisateur
    public void update(User user) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.merge(user);
            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Erreur lors de la modification de l'utilisateur.", e
            );
        }
    }

    // Supprimer un utilisateur
    public void delete(Integer id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            User user = session.get(User.class, id);

            if (user != null) {
                session.remove(user);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Erreur lors de la suppression de l'utilisateur.", e
            );
        }
    }
}
