package EserciziArray;
import java.util.Scanner;
public class ContatoreN {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
			int[] r = {10,2,10,7,10};
	        int contatore = 0;
	        
	        for (int i = 0; i < r.length; i++) {
	           if (r[i] == 10)
	           contatore++;
			}
			 System.out.println("Il numero 10 è presente " + contatore + " volte");

	scan.close();
}
}