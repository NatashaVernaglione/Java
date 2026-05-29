package EserciziIfAnnidati;
import java.util.Scanner;
public class CalcoloValoreAssoluto {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero numero
        System.out.println("Inserisci un numero numero intero");
        int a = scan.nextInt();
        

if (a > 0){
         System.out.println("il numero è positivo");
} else {
     if (a == 0){
        System.out.println("il numero è neutro");
    } else {
    System.out.println("il numero è negativo");
    // calcolo valore assoluto invertendo il segno
    int valoreassoluto = -a;
    System.out.println("il numero assoluto è " + valoreassoluto);
    }
}
scan.close();
    }
}
