package EserciziArray;
import java.util.Scanner;
public class ArrayNumeriNaturali {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = new int [10];
	        
	        for (int i = 0; i < 10; i++) {
				r [i] = i+1;
			}
	        for (int i = 0; i < 10; i++) {
				System.out.println(r[i]);
			}
	scan.close();
}
}