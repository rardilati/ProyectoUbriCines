package com.es.programacion.Tema7.proyectoUbriCines.services.api;

public interface BasicLoggerService {

    public boolean logAlta(String idUser);
    public boolean logLogin(String idUser);
    public void anadirFicheroLogger(String mensaje);
}
