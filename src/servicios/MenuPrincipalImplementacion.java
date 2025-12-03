/**
 * @author Luis
 * 3/12/2025
 * Menú principal que debe enlazar con el submenú
 */

package servicios;

import java.util.Scanner;

public class MenuPrincipalImplementacion {
	
	    public void mostrarMenu() {
	    	Scanner sc = new Scanner (System.in);
	               
	        byte opcion;

	        do {
	            System.out.println("### MENÚ PRINCIPAL ###");
	            System.out.println("0. Cerrar menú");
	            System.out.println("1. Abrir submenú");
	            System.out.print("Por favor, seleccione una opción: ");

	            opcion = sc.nextByte();

	            switch (opcion) {
	                case 0:
	                    System.out.println("Cerrando menú");
	                    break;

	                case 1:
	                    System.out.println("Abriendo submenú");
	                    break;

	                default:
	                    System.out.println("Por favor, introduzca 0 o 1");
	            }

	        } while (opcion != 0);

	       sc.close();
	    }
	}



	
	

	
	


