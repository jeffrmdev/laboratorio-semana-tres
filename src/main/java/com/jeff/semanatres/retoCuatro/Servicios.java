/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoCuatro;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author Jeff
 */
public class Servicios {

    public ArrayList<Tarea> tareas = new ArrayList();
    public Stack<Tarea> tareasCompletadas = new Stack();

    // 1 REGISTRAR TAREA
    public void registrarTarea(Scanner input) {
        int codigo;
        String descripcion;
        int prioridad;

        System.out.println("--- REGISTRAR TAREA ---");

        codigo = leerEntero(input, "Codigo de la tarea: ");

        if (existeCodigo(codigo)) {
            System.out.println("YA EXISTE UNA TAREA CON ESE CODIGO");
            return;
        }

        input.nextLine();

        System.out.print("Descripcion de la tarea: ");
        descripcion = input.nextLine();

        System.out.println("Prioridad:");
        System.out.println("1. Alta");
        System.out.println("2. Media");
        System.out.println("3. Baja");

        prioridad = leerEntero(input, "Seleccione la prioridad: ");

        while (prioridad < 1 || prioridad > 3) {
            System.out.println("PRIORIDAD NO VALIDA");
            prioridad = leerEntero(input, "Seleccione la prioridad: ");
        }

        Tarea tarea = new Tarea(codigo, descripcion, prioridad, "Pendiente");

        tareas.add(tarea);

        System.out.println("TAREA REGISTRADA CORRECTAMENTE");
    }

    // 2 BUSCAR TAREA POR CODIGO
    public void buscarTareaPorCodigo(Scanner input) {
        int codigo;
        int posicion;

        System.out.println("--- BUSCAR TAREA POR CODIGO ---");

        codigo = leerEntero(input, "Ingrese el codigo de la tarea: ");

        posicion = buscarTarea(codigo);

        if (posicion == -1) {
            System.out.println("NO SE HA ENCONTRADO LA TAREA");
        } else {
            System.out.println("TAREA ENCONTRADA");
            tareas.get(posicion).mostrarTarea();
        }
    }

    // 3 ORDENAR TAREAS POR PRIORIDAD
    public void ordenarTareasPorPrioridad() {
        System.out.println("--- ORDENAR TAREAS POR PRIORIDAD ---");

        if (tareas.isEmpty()) {
            System.out.println("NO HAY TAREAS REGISTRADAS");
            return;
        }

        Comparator<Tarea> comparadorPrioridad = new Comparator<Tarea>() {
            public int compare(Tarea tarea1, Tarea tarea2) {
                return Integer.compare(tarea1.getPrioridad(), tarea2.getPrioridad());
            }
        };

        for (int i = 0; i < tareas.size() - 1; i++) {
            for (int j = 0; j < tareas.size() - 1 - i; j++) {

                Tarea tareaActual = tareas.get(j);
                Tarea tareaSiguiente = tareas.get(j + 1);

                if (comparadorPrioridad.compare(tareaActual, tareaSiguiente) > 0) {
                    Tarea tareaAuxiliar = tareas.get(j);
                    tareas.set(j, tareas.get(j + 1));
                    tareas.set(j + 1, tareaAuxiliar);
                }
            }
        }

        System.out.println("TAREAS ORDENADAS POR PRIORIDAD");

        listarTareas();
    }

    // 4 MARCAR TAREA COMO COMPLETADA
    // 5 GUARDAR LAS TAREAS COMPLETADAS EN UNA PILA
    public void marcarTareaComoCompletada(Scanner input) {
        int codigo;
        int posicion;

        System.out.println("--- MARCAR TAREA COMO COMPLETADA ---");

        if (tareas.isEmpty()) {
            System.out.println("NO HAY TAREAS REGISTRADAS");
            return;
        }

        codigo = leerEntero(input, "Ingrese el codigo de la tarea: ");

        posicion = buscarTarea(codigo);

        if (posicion == -1) {
            System.out.println("NO SE HA ENCONTRADO LA TAREA");
            return;
        }

        if (tareas.get(posicion).getEstado().equalsIgnoreCase("Completada")) {
            System.out.println("LA TAREA YA ESTA COMPLETADA");
            return;
        }

        tareas.get(posicion).setEstado("Completada");

        tareasCompletadas.push(tareas.get(posicion));

        System.out.println("TAREA MARCADA COMO COMPLETADA");
        System.out.println("TAREA GUARDADA EN LA PILA DE COMPLETADAS");
    }

    // 6 MOSTRAR LA ULTIMA TAREA COMPLETADA
    public void mostrarUltimaTareaCompletada() {
        System.out.println("--- ULTIMA TAREA COMPLETADA ---");

        if (tareasCompletadas.isEmpty()) {
            System.out.println("NO HAY TAREAS COMPLETADAS");
            return;
        }

        Tarea ultimaTarea = tareasCompletadas.peek();

        ultimaTarea.mostrarTarea();
    }

    public void listarTareas() {
        System.out.println("\n--- LISTA DE TAREAS ---");

        if (tareas.isEmpty()) {
            System.out.println("NO HAY TAREAS REGISTRADAS");
            return;
        }

        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-10s %-35s %-15s %-15s%n", "Codigo", "Descripcion", "Prioridad", "Estado");
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < tareas.size(); i++) {
            mostrarTareaTabla(tareas.get(i));
        }

        System.out.println("--------------------------------------------------------------------------------");
    }

    public int buscarTarea(int codigo) {
        for (int i = 0; i < tareas.size(); i++) {
            if (tareas.get(i).getCodigo() == codigo) {
                return i;
            }
        }

        return -1;
    }

    public boolean existeCodigo(int codigo) {
        return buscarTarea(codigo) != -1;
    }

    public void mostrarTareaTabla(Tarea tarea) {
        System.out.printf(
                "%-10d %-35s %-15s %-15s%n",
                tarea.getCodigo(),
                tarea.getDescripcion(),
                tarea.obtenerPrioridadTexto(),
                tarea.getEstado()
        );
    }

    public int leerEntero(Scanner input, String mensaje) {
        System.out.print(mensaje);

        while (!input.hasNextInt()) {
            System.out.println("Debe ingresar un numero entero.");
            input.next();
            System.out.print(mensaje);
        }

        return input.nextInt();
    }
}
