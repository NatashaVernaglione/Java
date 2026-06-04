package EserciziArray;
import java.util.Scanner;
public class MediaNumeriArray {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = {1,2,50,7,20};
	        int somma = 0;
	        int media = 0;
	        
	        for (int i = 0; i < r.length; i++) {
	           somma += r[i];
	           media = somma / r.length;
			}
			 System.out.println("La media è: " + media);

	scan.close();
}
}