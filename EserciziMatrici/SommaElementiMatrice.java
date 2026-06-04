package EserciziMatrici;
import java.util.Scanner;
public class SommaElementiMatrice {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = new int [3][3];
	        // Stampa della matrice
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	                System.out.println("Inserisci valore [" + i + "][" + j + "]: ");
	                matrice [i] [j] = scan.nextInt();
	            }
	            System.out.println(); // va a capo dopo ogni riga
	        }
	        System.out.println(); //lascia un rigo vuoto
	       
	        //somma matrice
	        int somma = 0;
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	            somma += matrice [i][j];
	            } 
	        }
	        
	            System.out.print("La somma è " + somma);
	scan.close();
}
}