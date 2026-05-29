package EserciziIf;
import java.util.Scanner;
public class VerificaIntervallo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int a = scan.nextInt();
        

if (a >= 10 && a <= 50)
	System.out.println("Il numero è compreso nell'intervallo");
else
	System.out.println("Il numero non è compreso nell'intervallo");

scan.close();
    }
}