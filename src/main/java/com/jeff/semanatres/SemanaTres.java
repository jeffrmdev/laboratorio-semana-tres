/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.jeff.semanatres;

import java.util.Scanner;

/**
 *
 * @author Jeff
 */
public class SemanaTres {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Servicios servicio = new Servicios();
        Utilitarios util = new Utilitarios();
        
        int opcion;
        
        do {
            util.mostrarMenu();
            opcion = input.nextInt();
            
            input.nextLine();
            
            switch(opcion){
                case 1:
                    servicio.registrarPaciente(input);
                    break;
                    
                case 2:
                    servicio.atenderPaciente();
                    break;
                    
                case 3:
                    servicio.mostrarPacientesEnEspera();
                    break;
                    
                case 4:
                    servicio.buscarPaciente(input);
                    break;
                    
                case 5:
                    servicio.ordenarPacientes();
                    break;
                    
                case 0:
                    System.out.println("SALIDA DE PROGRAMA");
                    break;
                    
                default:
                    System.out.println("Opcion no valida!");
                    break;
            
            }
        
        } while (opcion != 0);
        
        input.close();
    }
}
