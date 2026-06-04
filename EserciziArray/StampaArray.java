package EserciziArray;
import java.util.Scanner;
public class StampaArray {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = {1,2,5,7,20};
	        
	        for (int i = 0; i < r.length; i++) {
				System.out.println(r[i]);
			}	        
	scan.close();
}
}