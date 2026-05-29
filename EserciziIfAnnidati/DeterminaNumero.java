package EserciziIfAnnidati;
import java.util.Scanner;
public class DeterminaNumero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un numero
        System.out.println("Inserisci un numero");
        int num = scan.nextInt();
        

if (num % 2 == 0){
    if (num % 5 == 0) {
       System.out.println("Il numero inserito è pari e divisibile per 5");
    } else{
        System.out.println("Il numero inserito è pari ma non divisibile per 5");
    }
} else {
    if (num % 5 == 0) {
       System.out.println("Il numero inserito è dispari e divisibile per 5");
    } else{
        System.out.println("Il numero inserito è dispari ma non divisibile per 5");
    }
}
scan.close();
    }
}