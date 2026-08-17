package com.es.programacion.Tema7.proyectoUbriCines.services.impl;

import com.es.programacion.Tema7.proyectoUser.model.UserUsuario;
import com.es.programacion.Tema7.proyectoUbriCines.services.api.BasicServiceUser;

import java.util.ArrayList;
import java.util.Scanner;

public class ServiceUser implements BasicServiceUser {

    // ATRIBUTOS
    ArrayList<UserUsuario> users; // Contiene todos los registros del fichero users.txt
    GestionFicheroUser gestion; // gestion es un objeto para poder llamar a los métodos de GestionFicheroUser

    public ServiceUser() {
        this.users = new ArrayList<>();
        this.gestion = new GestionFicheroUser();
        this.users = gestion.leerFicheroUser("src/resources/archivosTema7/users/users.txt");
    }
    ServiceLogger serviceLogger = new ServiceLogger();
    @Override
    public boolean altaUsuario() {
        Scanner scan = new Scanner(System.in);

        String idUsuario = "";
        String nameUsuario = "";
        String password = "";

        boolean isAdmin = false;

        System.out.println("Introduzca su id: ");
        idUsuario = scan.nextLine();

        if (!userExists(idUsuario)) {

            System.out.println("Introduzca su nombre: ");
            nameUsuario = scan.nextLine();

            System.out.println("Introduzca su password: ");
            password = scan.nextLine();

            gestion.anadirFicheroUsers(new UserUsuario(idUsuario,nameUsuario,password,isAdmin), "src/resources/archivosTema7/users/users.txt");
            serviceLogger.logAlta(idUsuario);
            return true;
        }else{
            System.out.println("Usuario duplicado");
        }

        return false;
    }

    @Override
    public boolean loginUsuario() {

        Scanner scan = new Scanner(System.in);
        String idUsuario = "";
        String passwordUsuario = "";

        System.out.print("Introduzca su idUsuario: ");
        idUsuario = scan.nextLine();

        // Comprobamos en el fichero si el idUser existe
        if (userExists(idUsuario)) {

            System.out.print("Introduzca su password: ");
            passwordUsuario = scan.nextLine();

            if (checkUser(idUsuario, passwordUsuario)) {

                System.out.println("Bienvenid@ " + idUsuario);
                serviceLogger.logLogin(idUsuario);
                return true;
            } else {
                System.out.println("Credenciales incorrectas");
                return false;
            }

        } else {
            System.out.println("El usuario no existe en el sistema");
            return false;
        }
    }

    @Override
    public boolean checkUser(String idUser, String password) {

        // 1º manera de hacerlo
        for (int i = 0; i < this.users.size(); i++) {
            UserUsuario usuario = this.users.get(i); // usuario es el elemento de la posicion i de users
            if (usuario.getId().equalsIgnoreCase(idUser) && usuario.getPass().equals(password)) {
                return true;
            }
        }

        // 2º manera de hacerlo
        /*
        for(User usuario : this.users) {
            if(usuario.getId().equalsIgnoreCase(idUser) && usuario.getPass().equals(password)) {
                return true;
            }
        }
         */

        // 3º manera de hacerlo
        /*
        return !this.users.stream()
                .filter(usuario -> usuario.getId().equalsIgnoreCase(idUser) && usuario.getPass().equals(password))
                .findFirst()
                .isEmpty();
        */

        return false;
    }

    @Override
    public boolean userExists(String idUser) {
        for (int i = 0; i < this.users.size(); i++) {
            UserUsuario usuario = this.users.get(i); // usuario es el elemento de la posicion i de users
            if (usuario.getId().equalsIgnoreCase(idUser)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void leerFicheroUsers() {
        this.users = gestion.leerFicheroUser("src/resources/archivosTema7/users/users.txt");
    }

    @Override
    public void anadirFicheroUsers(UserUsuario u) {
        gestion.anadirFicheroUsers(u, "src/resources/archivosTema7/users/users.txt");
    }

    @Override
    public void modificarFicheroUsers() {
        gestion.modificarFicheroUser(this.users, "src/resources/archivosTema7/users/users.txt");
    }
}

