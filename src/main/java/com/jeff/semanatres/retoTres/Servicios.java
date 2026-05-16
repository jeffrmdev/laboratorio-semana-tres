/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jeff.semanatres.retoTres;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author Jeff
 */
public class Servicios {

    private ArrayList<Producto> productos = new ArrayList<>();

    // 1 AGREGAR PRODUCTO
    public void agregarProducto(Scanner input) {
        int codigo;
        String nombre;
        double precio;
        int stock;

        System.out.println("--- AGREGAR PRODUCTO ---");

        codigo = leerEntero(input, "Código del producto: ");

        if (existeCodigo(codigo)) {
            System.out.println("YA EXISTE UN PRODUCTO CON ESE CÓDIGO");
            return;
        }

        input.nextLine();

        System.out.print("Nombre del producto: ");
        nombre = input.nextLine();

        precio = leerDouble(input, "Precio del producto: ");
        stock = leerEntero(input, "Stock del producto: ");

        Producto producto = new Producto(codigo, nombre, precio, stock);

        productos.add(producto);

        System.out.println("PRODUCTO AGREGADO CORRECTAMENTE");
    }

    // 2 LISTAR TODOS LOS PRODUCTOS
    public void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");

        if (productos.isEmpty()) {
            System.out.println("NO HAY PRODUCTOS REGISTRADOS");
            return;
        }

        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-15s %-10s%n", "Código", "Nombre", "Precio", "Stock");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < productos.size(); i++) {
            mostrarProductoTabla(productos.get(i));
        }

        System.out.println("----------------------------------------------------------------");
    }

    // 3 BUSCAR PRODUCTO POR CÓDIGO
    public void buscarProductoPorCodigo(Scanner input) {
        int codigo;
        int posicion;

        System.out.println("--- BUSCAR PRODUCTO POR CÓDIGO ---");

        codigo = leerEntero(input, "Ingrese el código del producto: ");

        posicion = buscarProducto(codigo);

        if (posicion == -1) {
            System.out.println("NO SE HA ENCONTRADO EL PRODUCTO");
        } else {
            System.out.println("PRODUCTO ENCONTRADO");
            productos.get(posicion).mostrarProducto();
        }
    }

    // 4 ORDENAR PRODUCTOS POR PRECIO DE MENOR A MAYOR
    public void ordenarProductosPorPrecio() {
        System.out.println("--- ORDENAR PRODUCTOS POR PRECIO ---");

        if (productos.isEmpty()) {
            System.out.println("NO HAY PRODUCTOS REGISTRADOS");
            return;
        }

        productos.sort(new Comparator<Producto>() {
            public int compare(Producto producto1, Producto producto2) {
                return Double.compare(producto1.getPrecio(), producto2.getPrecio());
            }
        });

        System.out.println("PRODUCTOS ORDENADOS POR PRECIO DE MENOR A MAYOR");

        listarProductos();
    }

    // 5 MOSTRAR PRODUCTOS CON STOCK MENOR A 5
    public void mostrarProductosStockBajo() {
        boolean hayProductos = false;

        System.out.println("\n--- PRODUCTOS CON STOCK MENOR A 5 ---");

        if (productos.isEmpty()) {
            System.out.println("NO HAY PRODUCTOS REGISTRADOS");
            return;
        }

        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-15s %-10s%n", "Código", "Nombre", "Precio", "Stock");
        System.out.println("----------------------------------------------------------------");

        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getStock() < 5) {
                mostrarProductoTabla(productos.get(i));
                hayProductos = true;
            }
        }

        if (!hayProductos) {
            System.out.println("NO HAY PRODUCTOS CON STOCK MENOR A 5");
        }

        System.out.println("----------------------------------------------------------------");
    }

    private int buscarProducto(int codigo) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getCodigo() == codigo) {
                return i;
            }
        }

        return -1;
    }

    private boolean existeCodigo(int codigo) {
        return buscarProducto(codigo) != -1;
    }

    private void mostrarProductoTabla(Producto producto) {
        System.out.printf(
                "%-10d %-25s $%-14.2f %-10d%n",
                producto.getCodigo(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock()
        );
    }

    public int leerEntero(Scanner input, String mensaje) {
        System.out.print(mensaje);

        while (!input.hasNextInt()) {
            System.out.println("Debe ingresar un número entero.");
            input.next();
            System.out.print(mensaje);
        }

        return input.nextInt();
    }

    public double leerDouble(Scanner input, String mensaje) {
        System.out.print(mensaje);

        while (!input.hasNextDouble()) {
            System.out.println("Debe ingresar un número decimal.");
            input.next();
            System.out.print(mensaje);
        }

        return input.nextDouble();
    }
}
