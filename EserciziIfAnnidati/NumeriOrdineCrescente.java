package EserciziIfAnnidati;
import java.util.Scanner;
public class NumeriOrdineCrescente {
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
        

if (a <= b){
    if (b <= c){
        System.out.println("i numeri sono in ordine crescente");
    } else {
        System.out.println("I numeri non sono in ordine crescente");
    }
} else {
    System.out.println("I numeri non sono in ordine crescente");
}
scan.close();
    }
}
