package EserciziIf;
import java.util.Scanner;
public class CalcoloEquazioneSecondoGrado {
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

        //calcolo discriminante delta
        int delta = (b * b) - (4 * a * c);
        

if (delta > 0){
    System.out.println("L'equazione ha una soluzione reali");
} else {
    if (delta == 0) {
       System.out.println("L'equazione ha una soluzione reali");
    } else{
        System.out.println("L'equazione non ha soluzioni reali");
    }
}
scan.close();
    }
}
