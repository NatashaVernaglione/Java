package EserciziCicliFor;

import java.util.Scanner;

public class SommaDispari {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il numero di dispari di cui calcolare la somma");
		int n = scan.nextInt();
		
		int somma = 0;
		
	        for (int i = 1; i <= n; i++) {
	           
	            //generare i dispari in sequenza
	            int dispari = 2 * i - 1;
	            System.out.print(dispari + " ");
	            somma = somma + dispari;
	            
	        }
	        
	        System.out.println();
	        // Visualizzazione della somma
	        System.out.print("La somma del numero naturale fino a "+ n + " termini è: " + somma);

        scan.close();
    }
}