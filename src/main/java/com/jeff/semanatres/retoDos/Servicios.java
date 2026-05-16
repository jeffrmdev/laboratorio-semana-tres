/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoDos;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

/**
 *
 * @author Jeff
 */
public class Servicios {
    public ArrayList<String> paginas = new ArrayList();

    public Stack<Integer> historialPaginas = new Stack();

    // 1 VISITAR NUEVA PAGINA
    public void visitarPagina(Scanner input) {
        String pagina;
        int posicion;

        System.out.println("--- VISITAR NUEVA PAGINA ---");

        System.out.print("Ingrese la pagina web: ");
        pagina = input.nextLine();

        paginas.add(pagina);

        posicion = paginas.size() - 1;

        historialPaginas.push(posicion);

        System.out.println("PAGINA VISITADA Y AGREGADA AL HISTORIAL");
        System.out.println("Pagina actual: " + pagina);
    }

    // 2 VOLVER A LA PAGINA ANTERIOR
    public void volverPaginaAnterior() {
        int posicion;

        System.out.println("--- VOLVER A LA PAGINA ANTERIOR ---");

        if (historialPaginas.isEmpty()) {
            System.out.println("NO HAY PAGINAS EN EL HISTORIAL");
            return;
        }

        posicion = historialPaginas.pop();

        System.out.println("Saliendo de: " + paginas.get(posicion));

        if (historialPaginas.isEmpty()) {
            System.out.println("NO EXISTE UNA PAGINA ANTERIOR");
        } else {
            int posicionActual = historialPaginas.peek();

            System.out.println("--- PAGINA ACTUAL ---");
            mostrarPagina(posicionActual);
        }
    }

    // 3 MOSTRAR HISTORIAL ACTUAL
    public void mostrarHistorialActual() {
        System.out.println("\n--- HISTORIAL ACTUAL ---");

        if (historialPaginas.isEmpty()) {
            System.out.println("NO HAY PAGINAS EN EL HISTORIAL");
            return;
        }

        System.out.println("------------------------------------------");
        System.out.printf("%-5s %-30s%n", "No", "Pagina visitada");
        System.out.println("------------------------------------------");

        int numero = 1;

        for (int i = historialPaginas.size() - 1; i >= 0; i--) {
            int posicion = historialPaginas.get(i);
            mostrarPaginaTabla(numero, posicion);
            numero++;
        }

        System.out.println("------------------------------------------");
    }

    // 4 BUSCAR PAGINA VISITADA
    public void buscarPagina(Scanner input) {
        int posicion = -1;

        System.out.println("--- BUSQUEDA DE PAGINA ---");
        System.out.print("Ingrese la pagina a buscar: ");
        String paginaBuscada = input.nextLine();
        System.out.println();

        for (int i = 0; i < paginas.size(); i++) {
            if (paginas.get(i).equalsIgnoreCase(paginaBuscada)) {
                posicion = i;
                break;
            }
        }

        if (posicion == -1) {
            System.out.println("NO SE HA ENCONTRADO LA PAGINA");
        } else {
            System.out.println("PAGINA ENCONTRADA");
            mostrarPagina(posicion);
        }
    }

    // 5 ORDENAR PAGINAS ALFABETICAMENTE
    public void ordenarPaginas() {
        System.out.println("--- ORDENAR PAGINAS ALFABETICAMENTE ---");

        if (historialPaginas.isEmpty()) {
            System.out.println("NO HAY PAGINAS EN EL HISTORIAL");
            return;
        }

        ArrayList<Integer> auxiliar = new ArrayList<>(historialPaginas);

        for (int i = 0; i < auxiliar.size() - 1; i++) {
            for (int j = 0; j < auxiliar.size() - 1 - i; j++) {

                int posicionActual = auxiliar.get(j);
                int posicionSiguiente = auxiliar.get(j + 1);

                String paginaActual = paginas.get(posicionActual);
                String paginaSiguiente = paginas.get(posicionSiguiente);

                if (paginaActual.compareToIgnoreCase(paginaSiguiente) > 0) {
                    int posicionAuxiliar = auxiliar.get(j);
                    auxiliar.set(j, auxiliar.get(j + 1));
                    auxiliar.set(j + 1, posicionAuxiliar);
                }
            }
        }

        System.out.println("\n--- REPORTE DE PAGINAS ORDENADAS ---");
        System.out.println("------------------------------------------");
        System.out.printf("%-5s %-30s%n", "No", "Pagina visitada");
        System.out.println("------------------------------------------");

        int numero = 1;

        for (Integer posicion : auxiliar) {
            mostrarPaginaTabla(numero, posicion);
            numero++;
        }

        System.out.println("------------------------------------------");
    }

    public void mostrarPagina(int posicion) {
        System.out.println("Pagina visitada: " + paginas.get(posicion));
    }

    public void mostrarPaginaTabla(int numero, int posicion) {
        System.out.printf(
                "%-5d %-30s%n",
                numero,
                paginas.get(posicion)
        );
    }
}
