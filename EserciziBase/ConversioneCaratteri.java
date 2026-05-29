package EserciziBase;
import java.util.Scanner;
public class ConversioneCaratteri {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	
	
	String b = a.toLowerCase();
		System.out.println(b);
	String c = a.toUpperCase();
		System.out.println(c);
	
	scan.close();
}
}