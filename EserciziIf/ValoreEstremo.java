package EserciziIf;
import java.util.Scanner;
public class ValoreEstremo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int a = scan.nextInt();
        
if ((a < -100) || (a > 100)) 
	System.out.println("Il numero è fuori dall'intervallo");
else
	System.out.println("Il numero è presente nell'intervallo");

scan.close();
    }
}