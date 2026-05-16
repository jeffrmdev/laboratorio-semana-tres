/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoCuatro;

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
            System.out.println("\n===== GESTION DE TAREAS ACADEMICAS =====");
            System.out.println("1. Registrar tarea");
            System.out.println("2. Buscar tarea por codigo");
            System.out.println("3. Ordenar tareas por prioridad");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Mostrar ultima tarea completada");
            System.out.println("6. Listar todas las tareas");
            System.out.println("0. Salir");

            opcion = servicios.leerEntero(input, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    servicios.registrarTarea(input);
                    break;

                case 2:
                    servicios.buscarTareaPorCodigo(input);
                    break;

                case 3:
                    servicios.ordenarTareasPorPrioridad();
                    break;

                case 4:
                    servicios.marcarTareaComoCompletada(input);
                    break;

                case 5:
                    servicios.mostrarUltimaTareaCompletada();
                    break;

                case 6:
                    servicios.listarTareas();
                    break;

                case 0:
                    System.out.println("SALIENDO DEL SISTEMA");
                    break;

                default:
                    System.out.println("OPCION NO VALIDA");
                    break;
            }

        } while (opcion != 0);

        input.close();
    }
}
