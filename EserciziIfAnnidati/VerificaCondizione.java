package EserciziIfAnnidati;
import java.util.Scanner;
public class VerificaCondizione {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int n = scan.nextInt();
        

if (n > 0){
    if (n < 100) {
        if (n % 2 == 0) {
            System.out.println("Il numero soddisfa tutti i requisiti");
        } else {
            System.out.println("Il numero non è pari");
        }
    } else {
        System.out.println("Il numero deve essere minore di 100");
    }
} else {
    System.out.println("Il numero non è positivo");
}
scan.close();
    }
}
