package EserciziIf;
import java.util.Scanner;
public class EstrazioneCarattere {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	     // Chiediamo all'utente di inserire un numero per la posizione del carattere da estrarre
	        System.out.println("Inserisci la posizione del carattere da estrarre");
	        int b = scan.nextInt();
	
	
	
	if (b > a.length()) {
		System.out.println("La posizione " + b + " non esiste");
	} else {
		int c = a.charAt(b);
	System.out.println("Alla posizione " + b + " si trova la lettera " + c);
	}
	
	scan.close();
}
}