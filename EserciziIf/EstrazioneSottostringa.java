package EserciziIf;
import java.util.Scanner;
public class EstrazioneSottostringa {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	int size = a.length();
	
	String primo = a.substring(0 , 3);
	String ultimo = a.substring(size - 3);
	
	
	if (size > 6){
		System.out.println("I primi caratteri sono: " + primo);
		System.out.println("Gli ultimi caratteri sono: " + ultimo);
	} else if (size == 6){
			System.out.println("i Caratteri sono quelli da te inseriti: " + a);
	} else {
		System.out.println("Troppi pochi caratteri per individuati");
	}
	
	scan.close();
}
}