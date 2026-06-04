package EserciziMatrici;
import java.util.Scanner;
public class RicercaNumeroMatrice {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };
		        System.out.println("Inserisci un numero:");
		        int n = scan.nextInt();
		        boolean trovato = false;
		        // Stampa della matrice
		        for (int i = 0; i < matrice.length; i++) {
		            for (int j = 0; j < matrice[i].length; j++) {
		                if (matrice[i][j] == n)
		                trovato = true;
		            }
		        }
		        if (trovato)
		            System.out.println("Il numero " + n + " è presente");
		        else
		            System.out.println("Il numero " + n + " non è presente");
	        
	scan.close();
}
}