package EserciziIf;
import java.util.Scanner;
public class VerficaSegno {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
    	// Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        
if ((a > 0) && (b > 0)) 
	System.out.println("I numeri sono entambi positivi");
else if ((a <0) && (b < 0)) 
	System.out.println("I numeri sono entrambi negativi");
else
	System.out.println("Un numero è positivo e uno negativo");

scan.close();
    }
}