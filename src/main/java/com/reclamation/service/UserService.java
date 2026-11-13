
package com.reclamation.service;

import com.reclamation.dao.UserDAO;
import com.reclamation.entity.User;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public boolean inscrire(User user) {

        if (user == null ||
                user.getNom() == null ||
                user.getPrenom() == null ||
                user.getEmail() == null ||
                user.getPassword() == null) {
            return false;
        }

        if (user.getNom().isBlank() ||
                user.getPrenom().isBlank() ||
                user.getEmail().isBlank() ||
                user.getPassword().isBlank()) {
            return false;
        }

        if (userDAO.chercherParEmail(user.getEmail()) != null) {
            return false;
        }

        user.setPassword(hasherMotDePasse(user.getPassword()));
        user.setRole("USER");

        return userDAO.ajouter(user);
    }

    public User connecter(String email, String password) {

        User user = userDAO.chercherParEmail(email);

        if (user != null &&
                verifierMotDePasse(password, user.getPassword())) {
            return user;
        }

        return null;
    }

    private String hasherMotDePasse(String password) {

        try {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);

            int iterations = 120000;

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations, 256
            );

            byte[] hash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return iterations + ":" +
                    Base64.getEncoder().encodeToString(salt) + ":" +
                    Base64.getEncoder().encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private boolean verifierMotDePasse(String password, String stored) {

        try {
            String[] parts = stored.split(":");

            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expectedHash = Base64.getDecoder().decode(parts[2]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt,
                    iterations, expectedHash.length * 8
            );

            byte[] actualHash = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            spec.clearPassword();

            return java.security.MessageDigest
                    .isEqual(expectedHash, actualHash);

        } catch (Exception e) {
            return false;
        }
    }
}
