package EserciziIf;
import java.util.Scanner;
public class NumeroDivisibile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int a = scan.nextInt();
        
if ((a % 3 == 0) && (a % 5 == 0))
	System.out.println("Il numero è divisibile per 3 e per 5");
else if ((a % 3 != 0) && (a % 5 != 0))
	System.out.println("Il numero non è divisibile per 3 e per 5");
else
	System.out.println("Il numero è divisibile per 3 o per 5");

scan.close();
    }
}