package EserciziIf;
import java.util.Scanner;
public class VerificaStringa {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	char primo = a.charAt(0);
	char ultimo = a.charAt(a.length() - 1);
	
	if (primo =='C' && ultimo == 'r'){
		System.out.println("Le condizioni non sono state entrambe soddisfatte");
	} else if (primo =='C' || ultimo == 'r'){
			System.out.println("Una sola condizione è stata soddisfatta");
	} else {
		System.out.println("Nessuna condizione è stata soddisfatta");
	}
	
	scan.close();
}
}