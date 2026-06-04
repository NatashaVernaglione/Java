package EserciziMatrici;
import java.util.Scanner;
public class StampaMatrice {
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
	        System.out.println();
	        System.out.println("matrice");
	        //risultato matrice
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	            	/* stampa ogni elemento separato da " - ",
	            	omettendo il separatore sull'ultimo elemento della riga*/
	                System.out.print(matrice [i][j] + (j < matrice[i].length - 1 ? " - " : ""));
	            }
	            System.out.println(); // va a capo dopo ogni riga
	        }
	 scan.close();
}
}