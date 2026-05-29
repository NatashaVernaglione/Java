package EserciziIfAnnidati;
import java.util.Scanner;
public class ClassificazioneNumero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int num = scan.nextInt();
        

if (num > 0){
    if (num % 2 == 0)
       System.out.println("Il numero inserito è positivo e pari");
    else
        System.out.println("Il numero inserito è positivo e dispari");
} else if (num < 0) {
    if (num % 2 == 0)
        System.out.println("Il numero inserito è negativo e pari");
     else
         System.out.println("Il numero inserito è negativo e dispari");

}
else
    System.out.println("Il numero inserito è zero");

scan.close();
    }
}