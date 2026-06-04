package EserciziMatrici;
import java.util.Scanner;
public class DiagonalePrincipale {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = new int [4][4];
	        
	        // Stampa della matrice
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	                System.out.println("Inserisci valore [" + i + "][" + j + "]: ");
	                matrice [i] [j] = scan.nextInt();
	            }
	            System.out.println(); // va a capo dopo ogni riga
	        }
	        System.out.println(); //lascia un rigo vuoto
	        
	        for (int i = 0; i < 4; i++) {
	            System.out.print(matrice[i][i] + " ");
	        }
	scan.close();
}
}