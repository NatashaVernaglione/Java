package EserciziBase;
import java.util.Scanner;
public class UnioneStringhe {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un primo testo");
	        String a = scan.nextLine();
	     // Chiediamo all'utente di inserire il carattere da estrarre
	        System.out.println("Inserisci il secondo testo");
	        String b = scan.nextLine();



	System.out.println("Il testo completo è: " + a + " " + b);
	
	scan.close();
}
}