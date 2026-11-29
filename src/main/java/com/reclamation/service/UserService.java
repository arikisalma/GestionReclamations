
package com.reclamation.service;

import com.reclamation.dao.UserDao;
import com.reclamation.entity.User;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

public class UserService {

    private final UserDao userDao = new UserDao();

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    // INSCRIPTION
    public void register(User user) {

        if (user == null) {
            throw new IllegalArgumentException("Utilisateur invalide.");
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email obligatoire.");
        }

        if (user.getPasswordHash() == null || user.getPasswordHash().isEmpty()) {
            throw new IllegalArgumentException("Mot de passe obligatoire.");
        }

        if (userDao.findByEmail(user.getEmail()) != null) {
            throw new IllegalArgumentException("Cet email existe déjà.");
        }

        // Le mot de passe reçu est en clair, on le hache avant stockage.
        String hash = hashPassword(user.getPasswordHash());

        user.setPasswordHash(hash);
        user.setRole("USER");

        userDao.save(user);
    }
    // CREER UN COMPTE ADMINISTRATEUR
    public void createAdmin(String nom, String prenom, String email, String password) {

        if (nom == null || nom.trim().isEmpty()
                || prenom == null || prenom.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        }

        // Vérifier si l'email existe déjà
        if (userDao.findByEmail(email.trim()) != null) {
            throw new IllegalArgumentException("Cet email existe déjà.");
        }

        // Créer le compte
        User admin = new User();

        admin.setNom(nom);
        admin.setPrenom(prenom);
        admin.setEmail(email.trim());

        // Hacher le mot de passe
        admin.setPasswordHash(hashPassword(password));

        // Attribuer le rôle administrateur
        admin.setRole("ADMIN");

        // Enregistrer dans la base de données
        userDao.save(admin);
    }

    // CONNEXION
    public User login(String email, String password) {

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        User user = userDao.findByEmail(email);

        if (user == null || user.getPasswordHash() == null) {
            return null;
        }

        if (verifyPassword(password, user.getPasswordHash())) {
            return user;
        }

        return null;
    }

    // HACHAGE PBKDF2
    private String hashPassword(String password) {

        try {
            byte[] salt = new byte[SALT_LENGTH];
            new SecureRandom().nextBytes(salt);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();
            spec.clearPassword();

            return ITERATIONS + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new RuntimeException("Erreur de hachage du mot de passe.", e);
        }
    }

    // VERIFICATION PBKDF2
    private boolean verifyPassword(String password, String storedHash) {

        try {
            String[] parts = storedHash.split(":");

            if (parts.length != 3) {
                return false;
            }

            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[2]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iterations,
                    expectedHash.length * 8
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] actualHash = factory.generateSecret(spec).getEncoded();
            spec.clearPassword();

            return MessageDigest.isEqual(expectedHash, actualHash);

        } catch (Exception e) {
            return false;
        }
    }

    // RECHERCHER PAR ID
    public User findById(Integer id) {
        return userDao.findById(id);
    }

    // LISTER LES UTILISATEURS
    public List<User> findAll() {
        return userDao.findAll();
    }

    // MODIFIER
    public void update(User user) {
        userDao.update(user);
    }

    // SUPPRIMER
    public void delete(Integer id) {
        userDao.delete(id);
    }
}
