package EserciziMatrici;
import java.util.Scanner;
public class MatriceIdentità {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[][] matrice = new int [4][4];
	        
	        for (int i = 0; i < 4; i++) {
	            for (int j = 0; j < 4; j++) {
	                if (i == j)
	                    matrice [i][j] = 1;
	                else
	                    matrice [i][j] = 0;
	            }
	        }
	        for (int i = 0; i < 4; i++) {
	            for (int j = 0; j < 4; j++) {
	                System.out.print(matrice[i][j] + " ");
	            }
	            System.out.println();
	        }
	        
	scan.close();
}
}