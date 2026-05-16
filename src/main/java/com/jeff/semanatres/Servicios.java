/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 *
 * @author Jeff
 */
public class Servicios {

    public ArrayList<String> nombres = new ArrayList();
    public ArrayList<String> cedulas = new ArrayList();
    public ArrayList<String> tiposConsulta = new ArrayList();

    public Queue<Integer> colaPacientes = new LinkedList();

    // 1 REGISTAR PACIENTES
    public void registrarPaciente(Scanner input) {
        String nombre, cedula, tipoConsulta;
        int posicion;

        System.out.println("--- REGISTRAR PACIENTE ---");

        System.out.print("Nombre: ");
        nombre = input.nextLine();

        System.out.print("Cedula: ");
        cedula = input.nextLine();

        System.out.print("Tipo de consulta: ");
        tipoConsulta = input.nextLine();

        nombres.add(nombre);
        cedulas.add(cedula);
        tiposConsulta.add(tipoConsulta);

        posicion = cedulas.size() - 1;

        colaPacientes.add(posicion);

        System.out.println("PACIENTE REGISTRADO Y AGREGADO A LA COLA");

    }

    // 2 ATENDER SIGUIENTE PACIENTE COLAS
    public void atenderPaciente() {
        int posicion;

        System.out.println("--- ATENDER PACIENTE ---");

        if (colaPacientes.isEmpty()) {
            System.out.println("NO HAY PACIENTES");
            return;
        }

        posicion = colaPacientes.poll();
        System.out.println("--- SE HA ATENDIDO AL PACIENTE ---");
        mostrarPaciente(posicion);
    }

    // 3 PACIENTES EN ESPERA
    public void mostrarPacientesEnEspera() {
        System.out.println("\n--- PACIENTES EN ESPERA ---");

        if (colaPacientes.isEmpty()) {
            System.out.println("NO HAY PACIENTES EN ESPERA");
            return;
        }

        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-5s %-25s %-15s %-20s%n", "N°", "Nombre", "Cedula", "Tipo consulta");
        System.out.println("---------------------------------------------------------------");

        int numero = 1;

        for (Integer posicion : colaPacientes) {
            mostrarPacienteTabla(numero, posicion);
            numero++;
        }

        System.out.println("---------------------------------------------------------------");
    }

    // 4 BUSCAR PACIENTE
    public void buscarPaciente(Scanner input) {      
        int posicion = -1;

        System.out.println("--- BUSQUEDA DE PACIENTE ---");
        System.out.print("Ingrese la cedula del paciente: ");
        String cedula = input.nextLine();
        System.out.println();

        for (int i = 0; i < cedulas.size(); i++) {
            if (cedulas.get(i).equals(cedula)) {
                posicion = i;
                break;
            }
        }

        if (posicion == -1) {
            System.out.println("NO SE HA ENCONTRADO EL PACIENTE");
        } else {
            mostrarPaciente(posicion);
        }
    }

    // 5 ORDENAR PACIENTE POR NOMBRE
    public void ordenarPacientes() {
        System.out.println("--- ORDENAR PACIENTES POR NOMBRE ---");

        if (colaPacientes.isEmpty()) {
            System.out.println("NO HAY PACIENTES");
            return;
        }

        ArrayList<Integer> auxiliar = new ArrayList<>(colaPacientes);

        for (int i = 0; i < auxiliar.size() - 1; i++) {
            for (int j = 0; j < auxiliar.size() - 1 - i; j++) {

                int posicionActual = auxiliar.get(j);
                int posicionSiguiente = auxiliar.get(j + 1);

                String nombreActual = nombres.get(posicionActual);
                String nombreSiguiente = nombres.get(posicionSiguiente);

                if (nombreActual.compareToIgnoreCase(nombreSiguiente) > 0) {
                    int posicionAuxiliar = auxiliar.get(j);
                    auxiliar.set(j, auxiliar.get(j + 1));
                    auxiliar.set(j + 1, posicionAuxiliar);
                }
            }
        }

        colaPacientes.clear();
        colaPacientes.addAll(auxiliar);

        System.out.println("Pacientes ordenados correctamente por nombre.");
    }

    public void mostrarPaciente(int posicion) {
        System.out.println("--- PACIENTE ---");
        System.out.println("Nombre: " + nombres.get(posicion));
        System.out.println("Cedula: " + cedulas.get(posicion));
        System.out.println("Tipo de consulta: " + tiposConsulta.get(posicion));
    }
    
    public void mostrarPacienteTabla(int numero, int posicion) {
    System.out.printf(
        "%-5d %-25s %-15s %-20s%n",
        numero,
        nombres.get(posicion),
        cedulas.get(posicion),
        tiposConsulta.get(posicion)
    );
}

}
