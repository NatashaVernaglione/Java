package EserciziIf;
import java.util.Scanner;
public class ControlloVelocità {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la velocità
        System.out.println("Inserisci la velocità");
        int v = scan.nextInt();

    	
        if (v <= 50)
        	System.out.println("Velocità regolare");
        else if (v <= 80)
        	System.out.println("Attenzione, stai superando il limite");
        else if (v <= 120)
        	System.out.println("Eccesso di Velocità");
        else
        	System.out.println("Multa garantita");	
        
        scan.close();
	}
}
