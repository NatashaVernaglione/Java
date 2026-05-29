package EserciziIf;
import java.util.Scanner;
public class CalcolatoreTasse {
	public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la sua età
        System.out.println("Inserisci l'importo speso ");
        int importo = scan.nextInt();
        
        if (importo <= 10000)
        	System.out.println("Nessuna tassa");
        else if (importo <= 30000)
        	System.out.println("10% di tasse");
        else if (importo <= 60000)
        	System.out.println("20% di tasse");  
        else
        	System.out.println("30% di tasse"); 	
        
        
        scan.close();
    }
}