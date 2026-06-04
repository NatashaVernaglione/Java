package EserciziMatrici;
import java.util.Scanner;
public class ProdottoMatriceScalare {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = {
		            {1,2,3},
		            {4,5,6},
		            {7,8,9}
		        };
		 //nuova matrice ottenuta dopo la moltiplicazione
		        int[][] moltiplicazione = new int [3][3];
		        //inserire lo scalare per cui moltiplicare la matrice inserita a sistema
		        System.out.println("Inserisci un numero");
		        int n = scan.nextInt();
		      
		        System.out.println(); //lascia un rigo vuoto
		       
		        
		        //moltiplicazione matrice
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 3; j++) {
		            moltiplicazione [i][j] = matrice[i][j] * n;
		            } 
		        }
		        for (int i = 0; i < 3; i++) {
		            for (int j = 0; j < 3; j++) {
		                System.out.print(moltiplicazione [i][j] + (j < matrice[i].length - 1 ? " - " : ""));
		            } 
		            System.out.println();
		        }
	        
	scan.close();
}
}