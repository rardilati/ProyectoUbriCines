package com.es.programacion.Tema7.proyectoUbriCines.services.impl;

import com.es.programacion.Tema7.proyectoUbriCines.services.api.BasicLoggerService;
import com.es.programacion.Tema7.proyectoUbriCines.services.impl.GestionFicheroLogger;

import java.time.LocalDateTime;

public class ServiceLogger implements BasicLoggerService {

    private GestionFicheroLogger gestion;

    public ServiceLogger() {
        this.gestion = new GestionFicheroLogger();
    }

    public ServiceLogger(GestionFicheroLogger gestion) {
        this.gestion = gestion;
    }

    @Override
    public boolean logAlta(String idUser) {
        gestion.anadirFicheroLog(idUser+";"+LocalDateTime.now()+";"+"logALta","src/resources/archivosTema7/Log/Logs.txt");
        return true;
    }

    @Override
    public boolean logLogin(String idUser) {
        gestion.anadirFicheroLog(idUser+";"+LocalDateTime.now()+";"+"logLogin","src/resources/archivosTema7/Log/Logs.txt");
        return true;
    }

    @Override
    public void anadirFicheroLogger(String mensaje) {

        this.gestion.anadirFicheroLog(mensaje, "src/resources/archivosTema7/Log/Logs.txt");

    }
}
