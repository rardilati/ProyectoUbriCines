package com.es.programacion.Tema7.proyectoUbriCines.services.api;

import com.es.programacion.Tema7.proyectoUbriCines.model.Butaca;

public interface BasicServiceCine {

    public void mostrarButaca();
    public boolean comprarEntrada();
    public boolean devolverEntrada();
    public boolean checkComprador(String idUser);

    public void leerFicheroCine();
    public void anadirFicheroCine(Butaca b);
    public void modificarFicheroCine();
}
