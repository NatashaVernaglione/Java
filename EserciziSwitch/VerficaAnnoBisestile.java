package EserciziSwitch;

import java.util.Scanner;

public class VerficaAnnoBisestile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire un anno
        System.out.println("Inserisci un anno");
        int anno = scan.nextInt();
        
        int codice;
        
if (anno % 400 == 0) //Bisestile
	codice = 0;
else if (anno % 100 == 0)
	codice = 1;
else if (anno % 4 == 0)
	codice = 2;
else
	codice = 3;

// Switch sul codice
switch (codice) {
    case 0:
    case 2:
        System.out.println("Anno bisestile");
        break;

    case 1:
    case 3:
        System.out.println("Anno NON bisestile");
        break;
}

scan.close();
    }
}