package EserciziIf;
import java.util.Scanner;
public class StatoAcqua {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire la temperatura
        System.out.println("Inserisci la temperatura");
        int t = scan.nextInt();
        

        if (t <= 0) 
        	System.out.println("Lo stato dell'acqua è solido, quindi ghiacciata");
        else if (t < 100)
        	System.out.println("Lo stato dell'acqua è liquido");
        else
        	System.out.println("Lo stato dell'acqua è gassoso, quindi vapore");
        	
scan.close();
    }
}