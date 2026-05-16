/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoCuatro;

/**
 *
 * @author Jeff
 */
public class Tarea {

    private int codigo;
    private String descripcion;
    private int prioridad;
    private String estado;

    public Tarea(int codigo, String descripcion, int prioridad, String estado) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void mostrarTarea() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Descripcion: " + descripcion);
        System.out.println("Prioridad: " + obtenerPrioridadTexto());
        System.out.println("Estado: " + estado);
    }

    public String obtenerPrioridadTexto() {
        switch (prioridad) {
            case 1:
                return "Alta";
            case 2:
                return "Media";
            case 3:
                return "Baja";
            default:
                return "No definida";
        }
    }
}