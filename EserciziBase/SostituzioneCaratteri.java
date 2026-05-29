package EserciziBase;
import java.util.Scanner;
public class SostituzioneCaratteri {
	public static void main (String[] args) {
		 Scanner scan = new Scanner(System.in);
	        // Chiediamo all'utente di inserire un testo
	        System.out.println("Inserisci un testo");
	        String a = scan.nextLine();
	
	
	
	String b = a.replace("a" , "@");
		System.out.println(b);
	
	scan.close();
}
}