package EserciziSwitch;

import java.util.Scanner;

public class VotazioneScolastica {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Inserire il numero");
		int n = scan.nextInt();
		
		
		switch (n) {
    	case 1:
    		System.out.println("Insufficiente");
    		break;
    	case 2:
    		System.out.println("Insufficiente");
    		break;
    	case 3:
    		System.out.println("Insufficiente");
    		break;
    	case 4:
    		System.out.println("Insufficiente");
    		break;
    	case 5:
    		System.out.println("Insufficiente");
    		break;
    	case 6:
    		System.out.println("Sufficiente");
    		break;
    	case 7:
    		System.out.println("Discreto");
    		break;
    	case 8:
    		System.out.println("Buono");
    		break;
    	case 9:
    		System.out.println("Ottimo");
    		break;
    	case 10:
    		System.out.println("Eccellente");
    		break;
    		default:
    			System.out.println("Il voto massimo è 10");
    			
    	}
	        
	       

        scan.close();
    }
}
