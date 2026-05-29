package EserciziIf;
import java.util.Scanner;
public class CalcolatoreSconto {
	public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la sua età
        System.out.println("Inserisci l'importo speso ");
        int importo = scan.nextInt();
        
        if (importo >= 2000)
        	System.out.println("20% di sconto");
        else if (importo >= 1000)
        	System.out.println("10% di sconto");
        else
        	System.out.println("Nessuno sconto");  
        
        
        scan.close();
    }
}