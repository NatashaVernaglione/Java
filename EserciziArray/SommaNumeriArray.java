package EserciziArray;
import java.util.Scanner;
public class SommaNumeriArray {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = {1,2,50,7,20};
	        int somma = 0;
	        
	        for (int i = 0; i < r.length; i++) {
	           somma += r[i];
			}
			 System.out.println("La somma è: " + somma);
	scan.close();
}
}