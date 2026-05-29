package EserciziIf;
import java.util.Scanner;
public class ValutazioneVoto {
	public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il voto
        System.out.println("Inserisci il voto");
        int a = scan.nextInt();

if (a >= 90)
	System.out.println("Ottimo");
else if (a >= 80)
	System.out.println("Buono");
else if (a >= 70)
	System.out.println("Sufficiente");
else if (a >= 60)
	System.out.println("Rimadato");
else
	System.out.println("Bocciato");
scan.close();
    }
}