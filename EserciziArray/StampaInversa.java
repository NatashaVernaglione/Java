package EserciziArray;
import java.util.Scanner;
public class StampaInversa {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = new int[100];
	        
	        for (int i = 0; i < r.length; i++) {
	           r[i] = 100 - i;
			}
			 for (int i = 0; i < r.length; i++){
			     System.out.println(r[i] + " ");
			 }        
	scan.close();
}
}