package com.es.programacion.Tema7.proyectoUbriCines.services.impl;

import com.es.programacion.Tema7.proyectoUbriCines.model.Butaca;
import com.es.programacion.Tema7.proyectoUbriCines.services.api.BasicServiceCine;


import java.sql.SQLOutput;
import java.util.Scanner;

public class ServiceCine implements BasicServiceCine {

    private String nombreCine;

    private static final int NFILAS = 10;
    private static final int NASIENTOS = 10;
    private Butaca[][] salaDeCine;

    private GestionFicheroCine gestion;

    //Constructor
    public ServiceCine(String nombreCine) {

        this.nombreCine = nombreCine;
        this.gestion = new GestionFicheroCine();
        this.salaDeCine = new Butaca[NFILAS][NASIENTOS];// Aquí, tendriamos un array bidimensional de Butaca, llenos de nulls.

        this.salaDeCine = gestion.leerFicheroCine("src/resources/archivosTema7/cine/entradas_vendidas.txt"); //Aquí vamos a leer el fichero para llenar el array de objetos Butacas


    }


    @Override
    public void mostrarButaca() {
        System.out.println("Disposición de las butacas en el cine:");

            for (int i = 0; i < NFILAS; i++) {
                for (int j = 0; j < NASIENTOS; j++) {
                    if (salaDeCine[i][j] != null) {
                        System.out.print("XX ");
                    } else {
                        System.out.print("__ ");
                    }
                }
                System.out.println(); // Nueva fila para la siguiente fila de butacas
            }

    }

    @Override
    public boolean comprarEntrada() {
        Scanner scan = new Scanner(System.in);
        try {
            System.out.println("Seleccione la fila y el asiento para comprar una entrada:");
            System.out.print("Fila: ");
            int fila = scan.nextInt();
            System.out.print("Asiento: ");
            int asiento = scan.nextInt();

            if (salaDeCine[fila][asiento] == null) {
                System.out.print("Ingrese su ID de usuario: ");
                String idUsuario = scan.next();
                salaDeCine[fila][asiento] = new Butaca(fila, asiento, idUsuario);
                gestion.anadirFicheroCine(new Butaca(fila, asiento, idUsuario)); //Actualizamos el archivo con la nueva compra
                System.out.println("Entrada comprada");
                return true;

            } else {
                System.out.println("El asiento seleccionado ya está ocupado.");
            }
        }catch (IndexOutOfBoundsException e) {
            System.err.println("Error: Fuera de rango.");
        }
        return false;
    }

    @Override
    public boolean devolverEntrada() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese su ID de usuario para devolver la entrada:");
        String idUsuario = scan.next();

        boolean entradaDevuelta = true;

        for (int i = 0; i < NFILAS; i++) {
            for (int j = 0; j < NASIENTOS; j++) {
                Butaca butaca = salaDeCine[i][j];
                if (butaca != null && butaca.getIdUser().equals(idUsuario)) {
                    // Si se encuentra una entrada del usuario, eliminarla y actualizar el archivo
                    salaDeCine[i][j] = null;
                    gestion.modificarFicheroCine(salaDeCine);
                    entradaDevuelta = true; // Se marca como true ya que se devolvió la entrada
                }

            }

            if (entradaDevuelta) {
                System.out.println("Entrada devuelta con éxito.");
                return true;
            } else {
                System.out.println("No se encontró ninguna entrada asociada al ID de usuario.");
                return false;
            }
        }
        return entradaDevuelta;

    }
    @Override
    public boolean checkComprador (String idUser){
            for (int i = 0; i < NFILAS; i++) {
                for (int j = 0; j < NASIENTOS; j++) {
                    Butaca butaca = salaDeCine[i][j];
                    if (butaca != null && butaca.getIdUser().equals(idUser)) {
                        return true;
                    }

                }
            }
            return false;
    }
    @Override
    public void leerFicheroCine () {
        salaDeCine =  gestion.leerFicheroCine("src/resources/archivosTema7/cine/entradas_vendidas.txt");
    }

    @Override
    public void anadirFicheroCine (Butaca b){
        gestion.anadirFicheroCine(b);
    }

    @Override
    public void modificarFicheroCine () {
        gestion.modificarFicheroCine(salaDeCine);
    }







}