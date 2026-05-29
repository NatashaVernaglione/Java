package EserciziIf;
import java.util.Scanner;
public class NumeroMaggiore {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        // Chiediamo all'utente di inserire il terzo numero
        System.out.println("Inserisci il terzo numero");
        int c = scan.nextInt();
        

if (a > b && a > c)
	System.out.println("Il numero maggiore è " + a);
 else if (b > a && b > c)
	 System.out.println("Il numero maggiore è " + b);
else
	System.out.println("Il numero maggiore è " + c);

scan.close();
    }
}