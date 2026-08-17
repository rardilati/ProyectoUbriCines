package com.es.programacion.Tema7.proyectoUbriCines;

import com.es.programacion.Tema7.proyectoUbriCines.services.impl.ServiceCine;
import com.es.programacion.Tema7.proyectoUbriCines.services.impl.ServiceUser;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        //Hacer un menu Alta y Login

        Scanner scan = new Scanner(System.in);

        ServiceUser serviceUser = new ServiceUser();
        ServiceCine serviceCine = new ServiceCine("UbriCine");


        int opc;

        do {
            System.out.println(""" 
                                   Bienvenid@os a Ubricine ¿Que desea hacer?
                                    1. Alta
                                    2. Login
                                    3. Mostrar Butacas
                                    4. Comprar Entradas   
                                    5. Devolver Entrada                              
                                    0. Salir
                                    Seleccione una opcion
                                                              
                                    """);
            opc = scan.nextInt();

            switch (opc) {

                case 1: //AltaUsuario(Registrarse)
                    serviceUser.altaUsuario();
                    break;

                case 2: //Login
                    if (serviceUser.loginUsuario()) {
                        int cineOpc;
                        do {
                            System.out.println(""" 
                                               ¿Qué desea hacer?
                                                1. Mostrar Butacas
                                                2. Comprar Entradas
                                                3. Devolver Entradas
                                                0. Salir
                                                """);
                            cineOpc = scan.nextInt();

                            switch (cineOpc) {
                                case 1:// Mostrar butacas ocupadas
                                    serviceCine.mostrarButaca();
                                    break;

                                case 2:// Comprar entrada
                                    serviceCine.comprarEntrada();
                                    break;

                                case 3:// Devolver entrada
                                    serviceCine.devolverEntrada();
                                    break;

                                case 0://Volver al menu
                                    System.out.println("Volviendo al menú principal...");
                                    break;

                                default:
                                    System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
                                    break;
                            }
                        } while (cineOpc != 0);
                    }
                    break;


                case 3:// Mostrar butacas
                    serviceCine.mostrarButaca();
                    break;

                case 4:// Comprar entrada
                    serviceCine.comprarEntrada();
                    break;

                case 5:// Devolver entrada
                    serviceCine.devolverEntrada();
                    break;

                case 0: //Salir
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
                    break;


            }


        }while(opc != 0);

        System.out.println("¡Hasta pronto!");

    }
}
