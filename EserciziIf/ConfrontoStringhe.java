package EserciziIf;
import java.util.Scanner;
public class ConfrontoStringhe {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un primo testo
	        System.out.println("Inserisci un primo testo");
	        String a = scan.nextLine();
	     // Chiediamo all'utente di inserire un secondo testo
	        System.out.println("Inserisci un secondo testo");
	        String b = scan.nextLine();
	
	
	
	if (a.equals(b))
		System.out.println("I due testi sono identici");
	else if (a.equalsIgnoreCase(b))
		System.out.println("I due testi sono simili");
	else
		System.out.println("I due testi non sono sono uguali");
	
	scan.close();
}
}