package EserciziIfAnnidati;
import java.util.Scanner;
public class SegnoZodiacale {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il giorno
        System.out.println("Inserisci il giorno di nascita");
        int giorno = scan.nextInt();
        
        
        //controllo giorno
        if (giorno < 1)
        	System.out.println("Il giorno è sbagliato");
        else if (giorno > 31)
        	System.out.println("Il giorno è sbagliato");
        else {  
        	System.out.println("Inserisci il mese di nascita");
            int mese = scan.nextInt();
            
    	if (mese == 1) {
    		if (giorno <= 19)
            	System.out.println("Capricorno");
    		else
            	System.out.println("Acquario");

    	} else if (mese == 2) {
    		if (giorno <= 19)
            	System.out.println("Acquario");
    		else
            	System.out.println("Pesci");
    	} else if (mese == 3) {
    		if (giorno <= 20)
            	System.out.println("Pesci");
    		else
            	System.out.println("Ariete");
    	} else if (mese == 4) {
    		if (giorno <= 20)
            	System.out.println("Ariete");
    		else
            	System.out.println("Toro");
    	} else if (mese == 5) {
    		if (giorno <= 20)
            	System.out.println("Toro");
    		else
            	System.out.println("Gemelli");
    	} else if (mese == 6) {
    		if (giorno <= 21)
            	System.out.println("Gemelli");
    		else
            	System.out.println("Cancro");
    	} else if (mese == 7) {
    		if (giorno <= 22)
            	System.out.println("Cancro");
    		else
            	System.out.println("Leone");
    	} else if (mese == 8) {
    		if (giorno <= 23)
            	System.out.println("Leone");
    		else
            	System.out.println("Vergine");
    	} else if (mese == 9) {
    		if (giorno <= 22)
            	System.out.println("Vergine");
    		else
            	System.out.println("Bilancia");
    	} else if (mese == 10) {
    		if (giorno <= 22)
            	System.out.println("Bilancia");
    		else
            	System.out.println("Scorpione");
    	} else if (mese == 11) {
    		if (giorno <= 21)
            	System.out.println("Scorpione");
    		else
            	System.out.println("Sagittario");
    	} else  if (mese == 12) {
    		if (giorno <= 21)
            	System.out.println("Sagittario");
    		else
            	System.out.println("Capricorno");
    	} else
    	System.out.println("Il mese è sbagliato");
        }
        
        scan.close();
	}
}
