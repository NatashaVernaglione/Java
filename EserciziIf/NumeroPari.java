package EserciziIf;
import java.util.Scanner;
public class NumeroPari {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        

if ((a % 2 == 0) || (b % 2 == 0))
	 System.out.println("Uno dei due numeri è pari" );
else
    System.out.println("Nessuno dei due numeri è pari");
scan.close();
    }
}
