package EserciziIfAnnidati;
import java.util.Scanner;
public class CategoriaAnni {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la sua età
        System.out.println("Inserisci la tua età: ");
        int num = scan.nextInt();
        

if (num >= 0){
    if (num <= 12){
        System.out.println("Sei un bambino");
    } else {
        if (num <= 19) {
        System.out.println("Sei un adolescente");
        } else {
            if (num <= 64) {
                System.out.println("Sei un adulto");
            } else {
                System.out.println("Sei un anziano");
            }
        }
    }
} else {
    System.out.println("non sei ancora Nato");
}
scan.close();
    }
}
