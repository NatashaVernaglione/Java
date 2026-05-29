package EserciziIf;
import java.util.Scanner;
public class ControlloCaratteri {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	char primo = a.charAt(0);
	char ultimo = a.charAt(a.length() - 1);
	
	if (primo == ultimo)
		System.out.println("Il primo e l'ultimo caratteri sono uguali");
	else
		System.out.println("Il primo e l'ultimo caratteri non sono uguali");
	
	scan.close();
}
}