package com.es.programacion.Tema7.proyectoUbriCines.services.impl;



import com.es.programacion.Tema7.proyectoUser.model.UserUsuario;

import java.io.*;
import java.util.ArrayList;

public class GestionFicheroUser {

    public ArrayList<UserUsuario> leerFicheroUser(String ruta){

        ArrayList<UserUsuario> arrUserTemporal = new ArrayList<>();

        try{
            // 1º Abrimos el fichero
            File ficheroUser = new File(ruta);

            // 2º Abrimos los flujos
            if(ficheroUser.exists() && ficheroUser.isFile() && ficheroUser.canRead()){

                FileReader fr = new FileReader(ficheroUser);
                BufferedReader br = new BufferedReader(fr);


                // 3º Operaramos con el fichero
                String linea = br.readLine();

                while(linea != null){

                    String id_user = "";
                    String name_user = "";
                    String pass_user = "";
                    String is_admin_user = "";

                    String[] datos = linea.split(":");

                    id_user = datos[0];
                    name_user = datos[1];
                    pass_user = datos[2];
                    is_admin_user = datos[3];


                    boolean isAdmin = Boolean.parseBoolean(is_admin_user);

                    UserUsuario usuario = new UserUsuario(id_user,name_user,pass_user,isAdmin);

                     arrUserTemporal.add(usuario);


                   linea = br.readLine();

                }

              // 5º Cerramos los flujos
                br.close();
                fr.close();

            }



        }catch(IOException e){
            e.printStackTrace();
        }

        return  arrUserTemporal;
    }




    public void modificarFicheroUser(ArrayList<UserUsuario> usuario, String ruta ){

        // 1º Abrimos el fichero
        File ficheroUser = new File(ruta);

        // 2º Comprobamos que existe
        if (ficheroUser.exists() && ficheroUser.isFile() && ficheroUser.canWrite()) {

            FileWriter fw = null;
            BufferedWriter bw = null;

            try {
                // 3º Abrimos los flujos de escritura
                fw = new FileWriter(ficheroUser, false);
                bw = new BufferedWriter(fw);

                // 4º 0peramos con el fichero
                for(UserUsuario u : usuario){
                    bw.write(u.getId());
                    bw.write(":");
                    bw.write(u.getName());
                    bw.write(":");
                    bw.write(u.getPass());
                    bw.write(":");
                    bw.write(u.isAdmin()+"");
                    bw.write("\n");

                }



             // 5º Cerrar flujos
                bw.close();
                fw.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void anadirFicheroUsers(UserUsuario u, String ruta) {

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
                bw.write(u.getId());
                bw.write(":");
                bw.write(u.getName());
                bw.write(":");
                bw.write(u.getPass());
                bw.write(":");
                bw.write(u.isAdmin()+"");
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
