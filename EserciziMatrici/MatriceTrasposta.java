package EserciziMatrici;
import java.util.Scanner;
public class MatriceTrasposta {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = new int [3][3];
	        int[][] trasposta = new int [3][3];
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	            System.out.print("Inserisci [" + i + "][" + j + "]: ");
	                matrice[i][j] = scan.nextInt();
	            } 
	        }
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	            trasposta[j][i] = matrice[i][j];
	            } 
	        }
	        System.out.println();
			System.out.println("Matrice trasposta:");

	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                System.out.print(trasposta[i][j] + " ");
	            }
	            System.out.println();
	        }
	        
	scan.close();
}
}