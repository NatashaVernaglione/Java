package EserciziBase;
import java.util.Scanner;
public class EstrazionePosizione {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	     // Chiediamo all'utente di inserire il carattere da estrarre
	        System.out.println("Inserisci il carattere da estrarre");
	        char b = scan.next().charAt(0);
	
	int c = a.indexOf(b);


	System.out.println("La posizione del carattere " + b + " è " + c);
	
	scan.close();
}
}