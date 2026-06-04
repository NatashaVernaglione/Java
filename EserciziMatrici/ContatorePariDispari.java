package EserciziMatrici;
import java.util.Scanner;
public class ContatorePariDispari {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = new int [3][3];
	        int pari = 0;
	        int dispari = 0;
	        System.out.println("La prima matrice");
	        // Stampa della matrice
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	                System.out.println("Inserisci valore [" + i + "][" + j + "]: ");
	                matrice [i] [j] = scan.nextInt();
	            }
	            System.out.println(); // va a capo dopo ogni riga
	        }
	        System.out.println(); //lascia un rigo vuoto
	        
	        //Conteggio pari o dispari
	        for (int i = 0; i < matrice.length; i++) {
	            for (int j = 0; j < matrice[i].length; j++) {
	                if (matrice [i][j] % 2 == 0)
	                pari++;
	                else
	                dispari++;
	            }
	        }
	            System.out.print("I numeri pari sono " + pari);
	            System.out.println(); // va a capo dopo ogni riga
	            System.out.print("I numeri dispari sono " + dispari);
	       
	scan.close();
}
}