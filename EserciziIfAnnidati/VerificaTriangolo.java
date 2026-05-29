package EserciziIfAnnidati;
import java.util.Scanner;
public class VerificaTriangolo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il primo lato
        System.out.println("Inserisci il primo lato");
        int a = scan.nextInt();
        // Chiediamo all'utente di inserire il secondo lato
        System.out.println("Inserisci il secondo lato");
        int b = scan.nextInt();
        // Chiediamo all'utente di inserire il terzo lato
        System.out.println("Inserisci il terzo lato");
        int c = scan.nextInt();
        

        if (a == b) {
            if (b == c) {
                System.out.println("E' un triangolo equilatero");
            } else {
                System.out.println("E' un triangolo isoscele");
            }
        } else if (b == c) {
            System.out.println("E' un triangolo isoscele");
        } else if (a == c) {
            System.out.println("E' un triangolo isoscele");
        } else {
            System.out.println("E' un triangolo scaleno");
        }
scan.close();
    }
}