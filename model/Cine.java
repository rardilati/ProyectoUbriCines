package com.es.programacion.Tema7.proyectoUbriCines.model;

public class Cine {

    //Atributos
    private String nombreCine;
    private int asientosSala;
    private int entradasVendidas;

    //Constructor
    public Cine(String nombreCine, int asientosSala, int entradasVendidas){
        this.nombreCine = nombreCine;
        this.asientosSala = asientosSala;
        this.entradasVendidas = entradasVendidas;
    }



    //Metodos
    public String getNombreCine() {
        return nombreCine;
    }

    public void setNombreCine(String nombreCine) {
        this.nombreCine = nombreCine;
    }

    public int getAsientosSala() {
        return asientosSala;
    }

    public void setAsientosSala(int asientosSala) {
        this.asientosSala = asientosSala;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public void setEntradasVendidas(int entradasVendidas) {
        this.entradasVendidas = entradasVendidas;
    }

    @Override
    public String toString() {
        return "Cine{" +
                "nombreCine='" + nombreCine + '\'' +
                ", asientosSala=" + asientosSala +
                ", entradasVendidas=" + entradasVendidas +
                '}';
    }
}
