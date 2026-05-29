package EserciziIf;
import java.util.Scanner;
public class Palindromo {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	        String pulita = a.toLowerCase().replaceAll(" ", "");
	
	        String stringaInvertita = new StringBuilder(pulita).reverse().toString();

	        // 3. Stampa del risultato
	        if (pulita.equals(stringaInvertita)) {
	            System.out.println("La stringa inserita È palindroma.");
	        } else {
	            System.out.println("La stringa inserita NON è palindroma.");
	        }

	        scan.close();
	}

}