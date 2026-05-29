package EserciziBase;
import java.util.Scanner;
public class LunghezzaStringa {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	int size = a.length();
	System.out.println(size);
	
	scan.close();
}
}