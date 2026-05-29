package EserciziCicliFor;

import java.util.Scanner;

public class SommaNumeriNaturali {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il  numero");
		int n = scan.nextInt();
		
		int somma = 0;
		
        // Visualizzazione dei numeri naturali
        System.out.print("I primi n numeri naturali sono: ");

        for (int i = n; i >= 1; i--) {
            System.out.print(i);

            if (i > 1) {
                System.out.print(", ");
            }
        }
        
        System.out.println();
        // Visualizzazione della somma
        System.out.print("La somma del numero naturale fino a "+ n + " termini: ");

        for (int i = 1; i <= n; i++) {
            somma = somma + i;

            System.out.print(i);

            if (i < n) {
                System.out.print("+");
            }
        }

        System.out.println(" = " + somma);

        scan.close();
    }
}