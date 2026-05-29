package EserciziIf;
import java.util.Scanner;
public class VerificaValori {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
    	// Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        
if (a == b)
	System.out.println("I numeri sono uguali");
else if (a == -b)
	System.out.println("I numeri sono opposti");
else
	System.out.println("I numeri sono diversi");

scan.close();
    }
}