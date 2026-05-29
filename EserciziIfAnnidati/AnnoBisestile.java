package EserciziIfAnnidati;

import java.util.Scanner;

public class AnnoBisestile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un anno
        System.out.println("Inserisci un anno");
        int anno = scan.nextInt();
        

if (anno % 4 == 0){
    if (anno % 100 == 0) {
        if (anno % 400 == 0) {
            System.out.println("L'anno è bisestile");
        } else{
            System.out.println("L'anno non è bisestile");
        }
    } else{
        System.out.println("L'anno è bisestile");
    }
} else {
    System.out.println("L'anno non è bisestile");
}
scan.close();
    }
}