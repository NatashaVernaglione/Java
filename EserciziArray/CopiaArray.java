package EserciziArray;
import java.util.Scanner;
public class CopiaArray {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] arrayOriginale = new int [5];
	        int[] arrayCopia = new int[arrayOriginale.length];
	        
	        System.out.println("Il primo array");
	        // Stampa della matrice
	        for (int i = 0; i < arrayOriginale.length; i++) {
	            System.out.println("Inserisci valore [" + i + "]");
	                arrayOriginale [i] = scan.nextInt();
	        }
	        
	        for (int i = 0; i < arrayOriginale.length; i++) {
	            arrayCopia[i] = arrayOriginale[i];
	        }
	        System.out.println(); //lascia un rigo vuoto
	        System.out.println("Array copiato:");
	        for (int i = 0; i < arrayCopia.length; i++) {
	            System.out.print(arrayCopia[i] + " ");
	        }
	       
	scan.close();
}
}