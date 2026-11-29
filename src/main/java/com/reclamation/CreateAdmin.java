package com.reclamation;

import com.reclamation.service.UserService;

public class CreateAdmin {

    public static void main(String[] args) {

        UserService userService = new UserService();

        userService.createAdmin(
                "Salma",
                "Hajar",
                "admin@gestionreclamations.com",
                "1234"
        );

        System.out.println("Compte administrateur créé avec succès !");
    }
}