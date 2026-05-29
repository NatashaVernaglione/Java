package EserciziIf;
import java.util.Scanner;
public class ControlloRange {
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
        

if (((a > b) && (a < c)) && ((a != b) && (a != c))) {
	System.out.println("Il numero " + a + " è compreso tra " + b + " e " + c );
	System.out.println("Il numero " + a + " è diverso sia da " + b + " che da " + c );
}else if (((a > b) && (a < c)) || ((a != b) && (a != c))) {
	System.out.println("Solo una condizione è soddisfata");
}else {
	System.out.println("Il numero " + a + " non è compreso tra " + b + " e " + c );
	System.out.println("Il numero " + a + " non è diverso sia da " + b + " che da " + c );
}
scan.close();
    }
}
