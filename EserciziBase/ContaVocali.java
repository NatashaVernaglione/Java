package EserciziBase;
import java.util.Scanner;
public class ContaVocali {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	        String b = a.toLowerCase();
	        
	        // Rimuove tutto ciò che NON è una vocale e calcola la lunghezza della stringa rimasta.
	        // (?i) rende la ricerca insensibile a maiuscole/minuscole.
	        // [^aeiou] significa "tutto ciò che NON è a, e, i, o, u".
	        int conteggioVocali = b.replaceAll("(?i)[^aeiou]", "").length();

	        // Stampa il risultato
	        System.out.println("La stringa contiene " + conteggioVocali + " vocali.");
	scan.close();
}
}