package com.es.programacion.Tema7.proyectoUbriCines.services.impl;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GestionFicheroLogger {
    public void anadirFicheroLog(String mensaje, String ruta) {

        // 1º Abrimos el fichero
        File ficheroUser = new File(ruta);

        // 2º Comprobamos que existe
        if (ficheroUser.exists() && ficheroUser.isFile() && ficheroUser.canWrite()) {

            FileWriter fw = null;
            BufferedWriter bw = null;

            try {
                // 3º Abrimos los flujos de escritura
                fw = new FileWriter(ficheroUser, true);
                bw = new BufferedWriter(fw);


                // 4º 0peramos con el fichero
                bw.write(mensaje);
                bw.write("\n");


                // 5º Cerrar flujos
                bw.close();
                fw.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }


    }
}
