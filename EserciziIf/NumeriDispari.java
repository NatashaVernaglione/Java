package EserciziIf;
import java.util.Scanner;
public class NumeriDispari {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo numero
        System.out.println("Inserisci il primo numero");
        int a = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il secondo numero");
        int b = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo numero
        System.out.println("Inserisci il terzo numero");
        int c = scan.nextInt();
        

if ((a % 2 != 0) && (b % 2 != 0) && (c % 2 != 0))
	 System.out.println("Tutti e tre i numeri sono dispari" );
else if ((a % 2 == 0) && (b % 2 == 0) && (c % 2 == 0))
	 System.out.println("Tutti e tre i numeri sono pari" );
else
    System.out.println("Uno dei numeri non è  dispari");
scan.close();
    }
}
