package EserciziIf;
import java.util.Scanner;
public class ClassificazioneAnni {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la sua età
        System.out.println("Inserisci la tua età: ");
        int num = scan.nextInt();
        

if (num >= 60)
	System.out.println("Sei anziano");
else if (num >= 20)
	System.out.println("Sei adulto");
else if (num >= 13)
	System.out.println("Sei adolescente");
else
	System.out.println("Sei bambino");       
scan.close();
    }
}
