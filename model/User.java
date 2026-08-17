package com.es.programacion.Tema7.proyectoUbriCines.model;

import java.util.Objects;

public class User {
    private String id;
    private String name;
    private String pass;
    private boolean isAdmin;


    public User (String id, String name, String pass, boolean isAdmin){
        this.id = id;
        this.name = name;
        this.pass = pass;
        this.isAdmin = isAdmin;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    @Override
    public String toString() {
        return "El nombre de usuario es: " + name + '\'' + "su id es: '" + id + '\'';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(this.id, user.id); //comparar solo el id
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, name, pass, isAdmin);
    }
}
