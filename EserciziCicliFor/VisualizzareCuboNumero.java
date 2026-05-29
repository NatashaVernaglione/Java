package EserciziCicliFor;

import java.util.Scanner;

public class VisualizzareCuboNumero {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il numero di termini");
		int n = scan.nextInt();
		
		
		
	        for (int i = 1; i <= n; i++) {
	           
	            //generare i dispari in sequenza
	            int moltiplicazione = i * i * i;
	            System.out.println();
		        // Visualizzazione della somma
		        System.out.print("Il numero è: " + i + " e il cubo di " + i + " è: " + moltiplicazione);
	        }
	        
	       

        scan.close();
    }
}
