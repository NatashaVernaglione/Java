package EserciziIf;
import java.util.Scanner;
public class TipologiaSaluto {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire l'orario
        System.out.println("Inserisci l'orario CEST");
        int h = scan.nextInt();
        
        if (h < 5)
        	System.out.println("Buonanotte");
        else if (h < 12)
        	System.out.println("Buongiorno");
        else if (h < 18)
        	System.out.println("Buon pomeriggio");
        else if (h < 22)
        	System.out.println("Buonasera");
        else if (h > 23)
        	System.out.println("Orario non valido");
        else
        	System.out.println("Buonanotte");
        	
        
        scan.close();
	}
}
