package servicios;

import java.util.Scanner;

public class OperativaImplementacion {

    private int base = 0; //base inicial de 0 para que no de error
    private Scanner sc; //si no hacia asi el scanner de esta parte me daba error

    public OperativaImplementacion(Scanner sc) {
        this.sc = sc;
    }

  /**
   * Solicito la base para el triángulo al usuario, cubriendo errores.
   *
   */
    public void solicitarBase() {
        System.out.print("Ingrese el tamaño de la base del triángulo: ");
        base = sc.nextInt();
        
        if (base <= 0) {
            System.out.println("La base debe ser mayor que 0.");
            base = 0;
        } else {
            System.out.println("Base registrada: " + base);
        }
    }

    /**
     * Parte en la que se dibuja el propio triángulo, con bucles independentes para base y altura
     * 
     */
    public void dibujarTriangulo() {
        if (base <= 0) {
            System.out.println("Ingrese una base positiva");
            return;
        }

        System.out.println("Este es su triángulo de base " + base + ":");
        for (int i = 1; i <= base; i++) { //bucle para base de triangulo
            for (int j = 1; j <= i; j++) { //bucle independiente para altura
                System.out.print("*");
            }
            System.out.println();
        }
    }
}



