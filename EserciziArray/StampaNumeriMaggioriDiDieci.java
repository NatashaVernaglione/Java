package EserciziArray;
import java.util.Scanner;
public class StampaNumeriMaggioriDiDieci {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
		 int[] r = {1,2,50,7,20};
	        
	        for (int i = 0; i < r.length; i++) {
	            if (r[i]>10)
				System.out.println(r[i]);
			}     
	scan.close();
}
}