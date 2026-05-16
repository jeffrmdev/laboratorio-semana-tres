/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoDos;

import java.util.Scanner;

/**
 *
 * @author Jeff
 */
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Servicios servicios = new Servicios();

        int opcion;

        do {
            System.out.println("\n--- HISTORIAL DE NAVEGACION ---");
            System.out.println("1. Visitar nueva pagina");
            System.out.println("2. Volver a la pagina anterior");
            System.out.println("3. Mostrar historial actual");
            System.out.println("4. Buscar pagina visitada");
            System.out.println("5. Ordenar paginas alfabeticamente");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = input.nextInt();
            input.nextLine();

            switch (opcion) {
                case 1:
                    servicios.visitarPagina(input);
                    break;

                case 2:
                    servicios.volverPaginaAnterior();
                    break;

                case 3:
                    servicios.mostrarHistorialActual();
                    break;

                case 4:
                    servicios.buscarPagina(input);
                    break;

                case 5:
                    servicios.ordenarPaginas();
                    break;

                case 0:
                    System.out.println("SALIENDO DEL SISTEMA");
                    break;

                default:
                    System.out.println("OPCION NO VALIDA");
                    break;
            }

        } while (opcion != 0);
    }
}