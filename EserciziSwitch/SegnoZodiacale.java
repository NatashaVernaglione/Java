package EserciziSwitch;
import java.util.Scanner;
public class SegnoZodiacale {
	public static void main(String[] args) {
        java.util.Scanner scan = new Scanner(System.in);
        // Chiediamo all'utente di inserire il giorno
        System.out.println("Inserisci il giorno di nascita");
        int giorno = scan.nextInt();
      
        
        //controllo giorno
        if (giorno < 1 || giorno > 31)
        	System.out.println("Il giorno è sbagliato");
        else 
        	  System.out.println("Inserisci il mese di nascita");
        int mese = scan.nextInt();
		switch (mese) {
		case 1:
			if (giorno <= 19)
            	System.out.println("Capricorno");
    		else
            	System.out.println("Acquario");
    		break;
    	case 2:
    		if (giorno <= 19)
            	System.out.println("Acquario");
    		else
            	System.out.println("Pesci");
    		break;
    	case 3:
    		if (giorno <= 20)
            	System.out.println("Pesci");
    		else
            	System.out.println("Ariete");
    		break;
    	case 4:
    		if (giorno <= 20)
            	System.out.println("Ariete");
    		else
            	System.out.println("Toro");
    		break;
    	case 5:
    		if (giorno <= 20)
            	System.out.println("Toro");
    		else
            	System.out.println("Gemelli");
    		break;
    	case 6:
    		if (giorno <= 21)
            	System.out.println("Gemelli");
    		else
            	System.out.println("Cancro");
    		break;
    	case 7:
    		if (giorno <= 22)
            	System.out.println("Cancro");
    		else
            	System.out.println("Leone");
    		break;
    	case 8:
    		if (giorno <= 23)
            	System.out.println("Leone");
    		else
            	System.out.println("Vergine");
    		break;
    	case 9:
    		if (giorno <= 22)
            	System.out.println("Vergine");
    		else
            	System.out.println("Bilancia");
    		break;
    	case 10:
    		if (giorno <= 22)
            	System.out.println("Bilancia");
    		else
            	System.out.println("Scorpione");
    		break;
    	case 11:
    		if (giorno <= 21)
            	System.out.println("Scorpione");
    		else
            	System.out.println("Sagittario");
    		break;
    	case 12:
    		if (giorno <= 21)
            	System.out.println("Sagittario");
    		else
            	System.out.println("Capricorno");
    		break;
    		default:
    			System.out.println("I mesi in un anno sono solo 12");
    			
    	
        }	
        
        scan.close();
	}
}
