package com.es.programacion.Tema7.proyectoUbriCines.services.impl;

import com.es.programacion.Tema7.proyectoUbriCines.model.Butaca;

import java.io.*;

public class GestionFicheroCine {


    public Butaca[][] leerFicheroCine(String ruta) {

        Butaca[][] salaDeCine = new Butaca[10][10];

        File ficheroCine = new File("src/resources/archivosTema7/cine/entradas_vendidas.txt");

       if (ficheroCine.exists() && ficheroCine.isFile() && ficheroCine.canRead()) {


            try {
                FileReader fr = new FileReader(ficheroCine);
                BufferedReader br = new BufferedReader(fr);

                String linea = br.readLine();

                while (linea != null) {

                    String fila = "";
                    String asiento = "";
                    String idUser = "";


                    String[] valores = linea.split(":");

                    fila = valores[0];
                    asiento = valores[1];
                    idUser = valores[2];

                    int nFila = 0;
                    int nAsiento = 0;

                    try {
                        nFila = Integer.parseInt(fila);
                        nAsiento = Integer.parseInt(asiento);

                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }

                    Butaca b = salaDeCine[nFila][nAsiento];

                    linea = br.readLine();

                }


                br.close();
                fr.close();


            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }

        }
          return salaDeCine;

    }


    public void modificarFicheroCine(Butaca[][] salaDeCine) {


        // 1º Abrimos el fichero
        File ficheroCine = new File("src/resources/archivosTema7/cine/entradas_vendidas.txt");

        // 2º Comprobamos que existe
        if (ficheroCine.exists() && ficheroCine.isFile() && ficheroCine.canWrite()) {

            FileWriter fw = null;
            BufferedWriter bw = null;

            try {
                fw = new FileWriter(ficheroCine, false);
                bw = new BufferedWriter(fw);

                for (int i = 0; i < salaDeCine.length; i++) {
                    for (int j = 0; j < salaDeCine[i].length; j++) {
                        Butaca b = salaDeCine[i][j];
                        if (b != null) {
                            bw.write(b.toString());
                            bw.write("\n");


                            bw.close();
                            fw.close();
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("Error");
            }
        }

    }
    public void anadirFicheroCine(Butaca b){

         // 1º Abrimos el fichero
         File ficheroCine = new File("src/resources/archivosTema7/cine/entradas_vendidas.txt");

         // 2º Comprobamos que existe
        if (ficheroCine.exists() && ficheroCine.isFile() && ficheroCine.canWrite()) {

                FileWriter fw = null;
                BufferedWriter bw = null;

                try {
                    // 3º Abrimos los flujos de escritura
                    fw = new FileWriter(ficheroCine, true);
                    bw = new BufferedWriter(fw);


                    // 4º 0peramos con el fichero
                    bw.write(b.toString());
                    bw.write("\n");

                    bw.close();
                    fw.close();
                } catch (IOException e) {
                    e.printStackTrace();

                }

        }

    }
}


