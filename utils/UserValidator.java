package com.es.programacion.Tema7.proyectoUbriCines.utils;

import com.es.programacion.Tema7.proyectoUbriCines.model.User;

import java.util.ArrayList;

public class UserValidator {
    public boolean validarCredenciales(String nameUsuario, String password, ArrayList<User> arrUserTemporal) {
        for (int i = 0; i < arrUserTemporal.size(); i++) {
            User u = arrUserTemporal.get(i);
            if (u.getName().equals(nameUsuario) && u.getPass().equals(password)) {
                return true; // Las credenciales son correctas
            }
        }
        return false; // Las credenciales son incorrectas
    }

}
