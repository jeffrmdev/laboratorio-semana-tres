/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoTres;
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
            System.out.println("\n--- REGISTRO DE PRODUCTOS ---");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar todos los productos");
            System.out.println("3. Buscar producto por codigo");
            System.out.println("4. Ordenar productos por precio");
            System.out.println("5. Mostrar productos con stock menor a 5");
            System.out.println("0. Salir");

            opcion = servicios.leerEntero(input, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    servicios.agregarProducto(input);
                    break;

                case 2:
                    servicios.listarProductos();
                    break;

                case 3:
                    servicios.buscarProductoPorCodigo(input);
                    break;

                case 4:
                    servicios.ordenarProductosPorPrecio();
                    break;

                case 5:
                    servicios.mostrarProductosStockBajo();
                    break;

                case 0:
                    System.out.println("SALIENDO DEL SISTEMA");
                    break;

                default:
                    System.out.println("OPCIÓN NO VÁLIDA");
                    break;
            }

        } while (opcion != 0);

        input.close();
    }
}
