package com.es.programacion.Tema7.proyectoUbriCines.services.api;

import com.es.programacion.Tema7.proyectoUser.model.UserUsuario;

public interface BasicServiceUser {
    public boolean altaUsuario();
    public boolean loginUsuario();
    public boolean checkUser(String idUser, String password);
    public boolean userExists(String idUser);
    public void leerFicheroUsers();
    public void anadirFicheroUsers(UserUsuario u);
    public void modificarFicheroUsers();
}
