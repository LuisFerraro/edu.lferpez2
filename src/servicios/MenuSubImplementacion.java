package servicios;

import java.util.Scanner;

public class MenuSubImplementacion {
	
	public void mostrarSubMenu() {
		Scanner sc = new Scanner (System.in);
        byte opcion;

        do {
            System.out.println("### SUBMENÚ ###");
            System.out.println("0. Solicitar tamaño de la base del triángulo");
            System.out.println("1. Dibujar triángulo");
            System.out.println("Seleccione una opción: ");

            opcion = sc.nextByte();

            switch (opcion) {
                case 0:
                	solicitarBase();
                    break;

                case 1:
                	dibujarTriangulo();
                    break;
             
                default:
                    System.out.println("Por favor, introduzca 0 o 1");
            }

        } while (opcion != 0);
        
        sc.close();
    }

	public void dibujarTriangulo() {
		
		
	}

	public void solicitarBase() {
		
		
	}
}
    