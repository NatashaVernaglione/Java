package EserciziIf;
import java.util.Scanner;
public class ControlloParola {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	
	
	if (a.contains("Java"))
		System.out.println("E' presente la parola Java");
	else
		System.out.println("Non è presente la parola Java");
	
	scan.close();
}
}